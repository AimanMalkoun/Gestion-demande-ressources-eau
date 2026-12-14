
/**
 * Entry point of the packaged jar.
 *
 * Java refuses to start a jar whose main class extends javafx.application.Application when JavaFX is
 * packaged inside the jar ("JavaFX runtime components are missing"). Starting from this class, which does
 * not extend Application, avoids that check.
 */
public class Launcher {

	public static void main(String[] args) {
		Main.main(args);
	}
}
