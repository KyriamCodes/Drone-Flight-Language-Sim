package no.uio.aeroscript.ast.stmt;

import no.uio.aeroscript.type.Battery;

class DockStatement extends Statement {
    public DockStatement(Battery drone) {
        super(drone);
    }

    @Override
    public void execute() {
        System.out.println("[Dock] Returning to base…");
        // According to Table 1 a dock with no extra parameters
        // restores battery to 100 % and prints the final state.
        drone.dockUsage();            // resets battery/altitude/distance
        System.out.println("[Dock] Final status:");
        System.out.println(drone);
    }
}