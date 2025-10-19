import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Student {
    private String nume=null;
    private String prenume=null;
    private String grupa=null;
    private List<Integer> note=null;
    public void assignGrades(Random rand){
        note.add(rand.nextInt(4,10));
    }

    public String getPrenume() {
        return prenume;
    }

    public void setPrenume(String prenume) {
        this.prenume = prenume;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public String getGrupa() {
        return grupa;
    }

    public void setGrupa(String grupa) {
        this.grupa = grupa;
    }

    public Student(String nume, String prenume, String grupa, List<Integer> note){
        this.nume=nume;
        this.prenume=prenume;
        this.grupa=grupa;
        this.note = note;
        for(int i=0;i<4;i++)
            assignGrades(new Random());
        System.out.println();
        System.out.println("Note " + prenume);
        for(Integer x:note)
            System.out.print(x + " ");
    }
    public float average(){
        float medie=0;
        boolean failed=false;
        for(Integer nota:this.note){
            medie+=nota;
            if(nota<5)
                failed=true;
        }
        if(failed)
            return 0;
        return (float)medie/note.size();
    }
    public int restanta(){
        int nr_restante=0;
        for(Integer nota:this.note){
            if(nota<5)
                nr_restante++;
        }
        return nr_restante;
    }

    public void afisare(){
        System.out.println("Elevul:" + this.nume + " " + this.prenume + " " + this.grupa+ " " + this.note);
    }
}
