
public class Mint extends Linux {

    // Linux Mint information
    private String founder = "Clement Lefebvre";
    private int releaseYear = 2006;
    private String basedOn = "Ubuntu";
    private String desktop = "Cinnamon";

    private String[] tools = {
        "APT",
        "Software Manager",
        "Update Manager",
        "Timeshift",
        "Nemo"
    };

    public void showMintInfo() {

        System.out.println("\n===== Linux Mint Information =====");

        System.out.println("Founder: " + founder);
        System.out.println("First Release: " + releaseYear);
        System.out.println("Based On: " + basedOn);
        System.out.println("Desktop Environment: " + desktop);

        System.out.println("\nMain Tools:");

        for (String tool : tools) {
            System.out.println("- " + tool);
        }
    }
}
