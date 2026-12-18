package second_oops.inheritance;

/**
 * Motorbike — a SECOND child of Vehicle.
 *
 * Having Car and Motorbike both extend Vehicle makes the structure a
 * HIERARCHICAL inheritance example: one parent, many children.
 * Both siblings inherit brand/year/start()/finalRule() independently and
 * neither knows anything about the other.
 */
public class Motorbike extends Vehicle {

    private boolean hasSidecar;

    public Motorbike(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
        System.out.println("  [Motorbike] constructor -> sidecar=" + hasSidecar);
    }

    @Override
    public void start() {
        System.out.println("[Motorbike] Kick-starting the bike.");
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("[Motorbike] Sidecar: " + (hasSidecar ? "yes" : "no"));
    }
}
