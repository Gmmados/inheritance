
public class Linux {

    // General linux information
    protected String creator = "Linus Torvalds";
    protected int creationYear = 1991;
    protected String type = "Open Source Operating System";
    protected String kernel = "Linux Kernel";

    public void showLinuxInfo() {

        System.out.println("===== Linux Information =====");
        System.out.println("Creator: " + creator);
        System.out.println("Creation Year: " + creationYear);
        System.out.println("Type: " + type);
        System.out.println("Kernel: " + kernel);
    }
}
