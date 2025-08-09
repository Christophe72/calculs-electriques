package controller;

import java.sql.DriverManager;
import java.sql.SQLException;

public class Connection {
    
    // Paramètres de connexion à PostgreSQL
    private static final String URL = "jdbc:postgresql://localhost:5432/calculs_electriques";
    private static final String USERNAME = "postgres";
    private static final String PASSWORD = "votre_mot_de_passe";
    private static final String DRIVER = "org.postgresql.Driver";
    
    // Instance unique pour le pattern Singleton
    private static Connection instance;
    private java.sql.Connection connection;
    
    // Constructeur privé pour empêcher l'instanciation directe
    private Connection() {
        try {
            // Charger le driver PostgreSQL
            Class.forName(DRIVER);
            this.connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Connexion à PostgreSQL établie avec succès !");
        } catch (ClassNotFoundException e) {
            System.err.println("Driver PostgreSQL non trouvé : " + e.getMessage());
            System.err.println("Assurez-vous d'avoir ajouté postgresql-42.x.x.jar au classpath");
        } catch (SQLException e) {
            System.err.println("Erreur de connexion à la base de données : " + e.getMessage());
            System.err.println("Vérifiez l'URL, nom d'utilisateur et mot de passe");
        }
    }
    
    /**
     * Méthode pour obtenir l'instance unique de la connexion (Singleton)
     * @return instance de Connection
     */
    public static Connection getInstance() {
        if (instance == null) {
            synchronized (Connection.class) {
                if (instance == null) {
                    instance = new Connection();
                }
            }
        }
        return instance;
    }
    
    /**
     * Obtenir la connexion à la base de données
     * @return java.sql.Connection object
     */
    public java.sql.Connection getConnection() {
        try {
            // Vérifier si la connexion est encore valide
            if (connection == null || connection.isClosed()) {
                // Recréer la connexion si elle est fermée
                Class.forName(DRIVER);
                connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                System.out.println("Connexion PostgreSQL rétablie");
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la vérification de la connexion : " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.err.println("Driver PostgreSQL non trouvé : " + e.getMessage());
        }
        return connection;
    }
    
    /**
     * Fermer la connexion à la base de données
     */
    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Connexion PostgreSQL fermée avec succès.");
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la fermeture de la connexion : " + e.getMessage());
        }
    }
    
    /**
     * Tester la connexion à la base de données
     * @return true si la connexion est réussie, false sinon
     */
    public boolean testConnection() {
        try {
            java.sql.Connection conn = getConnection();
            if (conn != null && !conn.isClosed()) {
                // Test avec une requête simple
                java.sql.Statement stmt = conn.createStatement();
                java.sql.ResultSet rs = stmt.executeQuery("SELECT 1");
                if (rs.next()) {
                    System.out.println("Test de connexion PostgreSQL réussi !");
                    rs.close();
                    stmt.close();
                    return true;
                }
            }
        } catch (SQLException e) {
            System.err.println("Test de connexion PostgreSQL échoué : " + e.getMessage());
        }
        return false;
    }
    
    /**
     * Créer une connexion avec des paramètres personnalisés
     * @param host adresse du serveur (ex: localhost)
     * @param port port du serveur (ex: 5432)
     * @param database nom de la base de données
     * @param username nom d'utilisateur
     * @param password mot de passe
     * @return java.sql.Connection object
     */
    public static java.sql.Connection createCustomConnection(String host, int port, 
            String database, String username, String password) {
        try {
            String customUrl = "jdbc:postgresql://" + host + ":" + port + "/" + database;
            Class.forName(DRIVER);
            System.out.println("Tentative de connexion à : " + customUrl);
            return DriverManager.getConnection(customUrl, username, password);
        } catch (ClassNotFoundException e) {
            System.err.println("Driver PostgreSQL non trouvé : " + e.getMessage());
        } catch (SQLException e) {
            System.err.println("Erreur de connexion personnalisée : " + e.getMessage());
        }
        return null;
    }
    
    /**
     * Méthode pour initialiser la base de données avec les tables nécessaires
     */
    public void initializeDatabase() {
        try {
            java.sql.Connection conn = getConnection();
            if (conn != null) {
                java.sql.Statement stmt = conn.createStatement();
                
                // Créer la table pour les calculs si elle n'existe pas
                String createTableSQL = """
                    CREATE TABLE IF NOT EXISTS calculs_resultats (
                        id SERIAL PRIMARY KEY,
                        type_calcul VARCHAR(50) NOT NULL,
                        parametres JSONB,
                        resultat DECIMAL(10,4),
                        unite VARCHAR(20),
                        date_calcul TIMESTAMP DEFAULT CURRENT_TIMESTAMP
                    )
                """;
                
                stmt.executeUpdate(createTableSQL);
                System.out.println("Table 'calculs_resultats' créée ou vérifiée avec succès");
                stmt.close();
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de l'initialisation de la base de données : " + e.getMessage());
        }
    }
    
    /**
     * Méthode pour obtenir les informations de connexion
     */
    public void getConnectionInfo() {
        try {
            java.sql.Connection conn = getConnection();
            if (conn != null && !conn.isClosed()) {
                java.sql.DatabaseMetaData metaData = conn.getMetaData();
                System.out.println("=== Informations de connexion PostgreSQL ===");
                System.out.println("URL: " + metaData.getURL());
                System.out.println("Nom d'utilisateur: " + metaData.getUserName());
                System.out.println("Version PostgreSQL: " + metaData.getDatabaseProductVersion());
                System.out.println("Driver: " + metaData.getDriverName());
                System.out.println("Version du driver: " + metaData.getDriverVersion());
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération des informations : " + e.getMessage());
        }
    }
    
    /**
     * Méthode principale pour tester la classe de connexion
     */
    public static void main(String[] args) {
        System.out.println("=== Test de la classe Connection PostgreSQL ===");
        
        // Test de la connexion
        Connection dbConnection = Connection.getInstance();
        
        if (dbConnection.testConnection()) {
            System.out.println("✓ La connexion à PostgreSQL fonctionne correctement !");
            
            // Afficher les informations de connexion
            dbConnection.getConnectionInfo();
            
            // Initialiser la base de données
            dbConnection.initializeDatabase();
            
        } else {
            System.out.println("✗ Problème de connexion à PostgreSQL.");
            System.out.println("Vérifiez que :");
            System.out.println("1. PostgreSQL est démarré");
            System.out.println("2. La base de données 'calculs_electriques' existe");
            System.out.println("3. Les paramètres de connexion sont corrects");
            System.out.println("4. Le driver PostgreSQL est dans le classpath");
        }
        
        // Fermer la connexion
        dbConnection.closeConnection();
    }
}