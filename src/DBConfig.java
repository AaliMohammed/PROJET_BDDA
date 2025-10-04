package minisgbd; // Bonnes pratiques : utiliser un package

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Représente la configuration de base du SGBDR.
 */
public class DBConfig {
    
    // Attribut
    private final String dbpath;

    // F. Constructeur
    public DBConfig(String dbpath) {
        if (dbpath == null || dbpath.trim().isEmpty()) {
            throw new IllegalArgumentException("Le chemin dbpath ne peut pas être vide.");
        }
        this.dbpath = dbpath;
    }

    // F. Méthode statique pour le chargement
    public static DBConfig LoadDBConfig(String fichierConfig) throws IOException {
        String loadedDbPath = null;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(fichierConfig))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Recherche et extraction de dbpath = 'valeur'
                if (line.trim().startsWith("dbpath =")) {
                    String[] parts = line.split("=", 2);
                    if (parts.length == 2) {
                        // Nettoyage (suppression des espaces et des guillemets)
                        loadedDbPath = parts[1].trim().replaceAll("['\"]", "");
                        break; 
                    }
                }
            }
        }
        
        if (loadedDbPath == null) {
            throw new IllegalArgumentException("Paramètre 'dbpath' non trouvé ou mal formaté dans le fichier de configuration.");
        }
        
        return new DBConfig(loadedDbPath);
    }
    
    public String getDbpath() {
        return dbpath;
    }
    
    @Override
    public String toString() {
        return "DBConfig [dbpath=" + dbpath + "]";
    }
}