package Connectivity;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ConnectionClass {

	private static Connection sqliteConnection = null;



	public static Connection getConnectionLocal() throws SQLException {

		if(sqliteConnection == null) {
			new File("src/SQLiteDB").mkdirs(); // SQLite creates the file, but not its folder
			sqliteConnection =  DriverManager.getConnection("jdbc:sqlite:src/SQLiteDB/gestiondeamndeeau.sqlite");
			createTablesIfMissing(sqliteConnection);
		}

		return sqliteConnection;
	}

	/* On first launch the database is empty: create the tables (same schema as before) and the default password "admin". */
	private static void createTablesIfMissing(Connection connection) throws SQLException {

		try (Statement statement = connection.createStatement()) {

			statement.executeUpdate("CREATE TABLE IF NOT EXISTS \"dossier\" ("
					+ "\"IdDossier\" INTEGER, \"Nom\" TEXT, \"Prenom\" TEXT, \"cin\" TEXT, \"cinImg\" BLOB,"
					+ " \"typeDemande\" TEXT, \"demandeCreusement\" BLOB, \"attistationPocession\" BLOB,"
					+ " \"Douar\" TEXT, \"Commune\" TEXT, \"Province\" TEXT, \"localisationPointEau\" TEXT,"
					+ " \"Debit\" REAL, \"Profendeur\" REAL, \"PlanDeau\" REAL, \"daaira\" TEXT, \"DateDepot\" TEXT,"
					+ " \"dateEnvoiABHOER\" TEXT, \"dateDebut_EP\" TEXT, \"dateFin_EP\" TEXT, \"dateSignature_PV\" TEXT,"
					+ " \"AvisDeCEP\" TEXT, \"DateEnvoiDuPV_ABHOER\" TEXT, \"AvisABHOER\" TEXT, \"Autorisation\" TEXT,"
					+ " \"qiyada\" TEXT, \"planImmo\" BLOB, \"nomImmobilier\" TEXT, \"idDossierYear\" TEXT)");

			statement.executeUpdate("CREATE TABLE IF NOT EXISTS \"login\" (\"Password\" TEXT)");

			boolean hasPassword;
			try (ResultSet result = statement.executeQuery("SELECT COUNT(*) FROM \"login\"")) {
				hasPassword = result.next() && result.getInt(1) > 0;
			}
			if (!hasPassword)
				statement.executeUpdate("INSERT INTO \"login\"(\"Password\") VALUES ('admin')");
		}
	}

}