package Encapsulation;

public class Alumno {

    private int nota;

    public void setNota(int nota) {

        if(nota >= 0 && nota <= 100) {
            this.nota = nota;
        }
    }

    public int getNota() {
        return nota;
    }
}
