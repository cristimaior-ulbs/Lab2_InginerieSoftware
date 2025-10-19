import java.util.*;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        List<Integer> x=new ArrayList<>();
        List<Integer> y=new ArrayList<>();
        List<Integer> xPlusY=new ArrayList<>();
        Set<Integer> zSet = new TreeSet<>();
        List<Integer> xMinusY = new ArrayList<>();
        int p=4;
        List<Integer> xPlusYLimitedByP = new ArrayList<>();
        Random intervalNumber = new Random();
        System.out.println("Lista x");
        for(int i=0;i<5;i++){
            x.add(intervalNumber.nextInt(0,10));
            System.out.print(x.get(i)+ " ");
            xPlusY.add(x.get(i));
        }
        System.out.println();
        System.out.println("Lista y");
        for(int i=0;i<7;i++) {
            y.add(intervalNumber.nextInt(0, 10));
            System.out.print(y.get(i)+ " ");
            xPlusY.add(y.get(i));
        }
        Collections.sort(x);
        Collections.sort(y);
        Collections.sort(xPlusY);
        System.out.println();
        System.out.print("Lista x+y");
        for(int i=0;i<x.size()+y.size();i++) {
            System.out.print(xPlusY.get(i)+" ");
        }
        zSet = x.stream().filter(y::contains).collect(Collectors.toSet());
        System.out.println();
        System.out.println("Lista x inters y");
        System.out.print(zSet);
        xMinusY.addAll(x);
        xMinusY.removeAll(y);
        System.out.println();
        System.out.println("Lista x-y");
        for(int i=0;i<xMinusY.size();i++)
            System.out.print(xMinusY.get(i)+" ");
        xPlusYLimitedByP.addAll(xPlusY);
        xPlusYLimitedByP = xPlusY.stream().filter( (num) -> num>5).toList();
        System.out.println();
        System.out.println("mulţimea elementelor din x şi y ce nu depăşesc valoarea "+ p);

        for(Integer number:xPlusYLimitedByP)
            System.out.print(number+ " ");
        System.out.println();
        System.out.println("2.7.2");
        List<Student> listaStudenti = new ArrayList<>();
        listaStudenti.add(new Student("Maior","Cristi","C31",new ArrayList<Integer>()));
        listaStudenti.add(new Student("Popescu","Andrei","C32",new ArrayList<Integer>()));
        listaStudenti.add(new Student("Moldovan","Marian","C32",new ArrayList<Integer>()));
        listaStudenti.add(new Student("Muntean","Flavius","C33",new ArrayList<Integer>()));
        listaStudenti.sort(new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                int c = o1.getGrupa().compareTo(o2.getGrupa());
                if(c != 0)
                    return c;
                c = o1.getNume().compareTo(o2.getNume());
                if(c != 0)
                    return c;
                return o1.getPrenume().compareTo(o2.getPrenume());
            }
        });
        System.out.println();
        System.out.println("Sortare b1");
        for(Student student:listaStudenti)
            student.afisare();

        listaStudenti.sort(new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                return (-1)*Float.compare(o1.average(),o2.average());
            }
        });
        System.out.println();
        System.out.println("Sortare b2");
        for(Student student:listaStudenti)
            student.afisare();
        listaStudenti.sort(new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2) {
                return (-1)*Integer.compare(o1.restanta(),o2.restanta());
            }
        });
        System.out.println();
        System.out.println("Sortare b3");
        for(Student student:listaStudenti)
            student.afisare();
    }
}