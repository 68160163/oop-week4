import java.io.*;
import java.util.*;

class Student {
    String id;
    int mid, fin, asg, total;
    char grade;

    Student(String id, int mid, int fin, int asg) {
        this.id = id;
        this.mid = mid;
        this.fin = fin;
        this.asg = asg;
        this.total = mid + fin + asg;
        this.grade = calGrade(total);
    }

    private char calGrade(int t) {
        if (t >= 80) return 'A';
        else if (t >= 70) return 'B';
        else if (t >= 60) return 'C';
        else if (t >= 50) return 'D';
        else return 'F';
    }
}

public class ReportAll {

    static final String BASE = "D:\\68160163\\";

    public static void main(String[] args) {
        String[] files = {
                BASE + "mark1.txt",
                BASE + "mark2.txt",
                BASE + "mark3.txt"
        };

        String outFile = BASE + "reportAll.txt";

        try {
            PrintWriter out = new PrintWriter(new FileWriter(outFile));
            List<Student> all = new ArrayList<>();

            for (int i = 0; i < files.length; i++) {
                List<Student> group = readGroup(files[i]);
                all.addAll(group);
                writeGroup(out, group, i + 1);
                out.println("------------------------------------------------------------\n");
            }

            writeAllSummary(out, all);
            out.close();

            System.out.println("สร้างไฟล์ reportAll.txt สำเร็จแล้ว");

        } catch (Exception e) {
            System.out.println("เกิดข้อผิดพลาด : " + e.getMessage());
        }
    }

    // อ่านไฟล์แต่ละกลุ่ม
    static List<Student> readGroup(String file) throws Exception {
        List<Student> list = new ArrayList<>();
        Scanner sc = new Scanner(new File(file));

        while (sc.hasNext()) {
            String id = sc.next();
            int mid = sc.nextInt();
            int fin = sc.nextInt();
            int asg = sc.nextInt();
            list.add(new Student(id, mid, fin, asg));
        }
        sc.close();
        return list;
    }

    // แสดงรายงานแต่ละกลุ่ม
    static void writeGroup(PrintWriter out, List<Student> g, int no) {

        out.println("Group " + no);
        out.println("ID\tMid\tFinal\tAssign\tTotal\tGrade");

        int[] grade = new int[5];
        double sumMid = 0, sumFin = 0, sumAsg = 0, sumTot = 0;

        int maxMid = -1, maxFin = -1, maxAsg = -1, maxTot = -1;
        int minMid = 999, minFin = 999, minAsg = 999, minTot = 999;

        for (Student s : g) {
            out.printf("%s\t%d\t%d\t%d\t%d\t%c\n",
                    s.id, s.mid, s.fin, s.asg, s.total, s.grade);

            sumMid += s.mid;
            sumFin += s.fin;
            sumAsg += s.asg;
            sumTot += s.total;

            maxMid = Math.max(maxMid, s.mid);
            maxFin = Math.max(maxFin, s.fin);
            maxAsg = Math.max(maxAsg, s.asg);
            maxTot = Math.max(maxTot, s.total);

            minMid = Math.min(minMid, s.mid);
            minFin = Math.min(minFin, s.fin);
            minAsg = Math.min(minAsg, s.asg);
            minTot = Math.min(minTot, s.total);

            switch (s.grade) {
                case 'A': grade[0]++; break;
                case 'B': grade[1]++; break;
                case 'C': grade[2]++; break;
                case 'D': grade[3]++; break;
                case 'F': grade[4]++; break;
            }
        }

        int n = g.size();
        double avgMid = sumMid / n;
        double avgFin = sumFin / n;
        double avgAsg = sumAsg / n;
        double avgTot = sumTot / n;

        double sdMid = 0, sdFin = 0, sdAsg = 0, sdTot = 0;
        for (Student s : g) {
            sdMid += Math.pow(s.mid - avgMid, 2);
            sdFin += Math.pow(s.fin - avgFin, 2);
            sdAsg += Math.pow(s.asg - avgAsg, 2);
            sdTot += Math.pow(s.total - avgTot, 2);
        }

        sdMid = Math.sqrt(sdMid / n);
        sdFin = Math.sqrt(sdFin / n);
        sdAsg = Math.sqrt(sdAsg / n);
        sdTot = Math.sqrt(sdTot / n);

        out.println("\nMax\t" + maxMid + "\t" + maxFin + "\t" + maxAsg + "\t" + maxTot);
        out.println("Min\t" + minMid + "\t" + minFin + "\t" + minAsg + "\t" + minTot);

        out.printf("Average\t%.2f\t%.2f\t%.2f\t%.2f\n",
                avgMid, avgFin, avgAsg, avgTot);

        out.printf("SD\t%.2f\t%.2f\t%.2f\t%.2f\n",
                sdMid, sdFin, sdAsg, sdTot);

        out.println("\nGrade Summary");
        out.println("A = " + grade[0]);
        out.println("B = " + grade[1]);
        out.println("C = " + grade[2]);
        out.println("D = " + grade[3]);
        out.println("F = " + grade[4]);
    }

    // สรุปรวมทุกกลุ่ม
    static void writeAllSummary(PrintWriter out, List<Student> all) {

        int[] grade = new int[5];
        double sumMid = 0, sumFin = 0, sumAsg = 0, sumTot = 0;

        int maxMid = -1, maxFin = -1, maxAsg = -1, maxTot = -1;
        int minMid = 999, minFin = 999, minAsg = 999, minTot = 999;

        for (Student s : all) {
            sumMid += s.mid;
            sumFin += s.fin;
            sumAsg += s.asg;
            sumTot += s.total;

            maxMid = Math.max(maxMid, s.mid);
            maxFin = Math.max(maxFin, s.fin);
            maxAsg = Math.max(maxAsg, s.asg);
            maxTot = Math.max(maxTot, s.total);

            minMid = Math.min(minMid, s.mid);
            minFin = Math.min(minFin, s.fin);
            minAsg = Math.min(minAsg, s.asg);
            minTot = Math.min(minTot, s.total);

            switch (s.grade) {
                case 'A': grade[0]++; break;
                case 'B': grade[1]++; break;
                case 'C': grade[2]++; break;
                case 'D': grade[3]++; break;
                case 'F': grade[4]++; break;
            }
        }

        int n = all.size();
        double avgMid = sumMid / n;
        double avgFin = sumFin / n;
        double avgAsg = sumAsg / n;
        double avgTot = sumTot / n;

        double sdMid = 0, sdFin = 0, sdAsg = 0, sdTot = 0;
        for (Student s : all) {
            sdMid += Math.pow(s.mid - avgMid, 2);
            sdFin += Math.pow(s.fin - avgFin, 2);
            sdAsg += Math.pow(s.asg - avgAsg, 2);
            sdTot += Math.pow(s.total - avgTot, 2);
        }

        sdMid = Math.sqrt(sdMid / n);
        sdFin = Math.sqrt(sdFin / n);
        sdAsg = Math.sqrt(sdAsg / n);
        sdTot = Math.sqrt(sdTot / n);

        out.println("All Groups");
        out.println("Max\t" + maxMid + "\t" + maxFin + "\t" + maxAsg + "\t" + maxTot);
        out.println("Min\t" + minMid + "\t" + minFin + "\t" + minAsg + "\t" + minTot);

        out.printf("Average\t%.2f\t%.2f\t%.2f\t%.2f\n",
                avgMid, avgFin, avgAsg, avgTot);

        out.printf("SD\t%.2f\t%.2f\t%.2f\t%.2f\n",
                sdMid, sdFin, sdAsg, sdTot);

        out.println("\nGrade Summary For All Groups");
        out.println("A = " + grade[0]);
        out.println("B = " + grade[1]);
        out.println("C = " + grade[2]);
        out.println("D = " + grade[3]);
        out.println("F = " + grade[4]);
    }
}
