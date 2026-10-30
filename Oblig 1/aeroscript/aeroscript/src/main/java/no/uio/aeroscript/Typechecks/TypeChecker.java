package no.uio.aeroscript.Typechecks;

import no.uio.aeroscript.ast.stmt.ProgramNode;

public class TypeChecker {


    private final ProgramNode program;

    public TypeChecker(ProgramNode program) {
        this.program = program;
    }

    public void check() {
        //program.typeCheck();
    }
}
