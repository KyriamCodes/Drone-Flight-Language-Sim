package no.uio.aeroscript.stmt;

import no.uio.aeroscript.ast.stmt.ActionNode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class ActionNodeTest {
    protected ActionNode ac;


    @BeforeEach
    void setup(){ ac = new ActionNode();}


    @Test
    void moveWithNegativeNumbers(){
        ac.acMoveMeter("X",-5);
    }




}
