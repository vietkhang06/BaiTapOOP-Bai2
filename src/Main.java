import java.util.Scanner;

class Point2D {
    private double x, y;
    public Point2D() {
        x = y = 0.0;
    }

    public Point2D(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double layX() {
        return x;
    }

    public double layY() {
        return y;
    }

    public void thietLapX(double x) {
        this.x = x;
    }

    public void thietLapY(double y) {
        this.y = y;
    }

    public void diChuyen(double vectorX, double vectorY) {
        this.x += vectorX;
        this.y += vectorY;
    }

    public double tinhKhoangCach(Point2D o) {
        return Math.sqrt(Math.pow(this.x - o.x, 2) + Math.pow(this.y - o.y, 2));
    }

    public void nhap(Scanner scanner) {
        x = scanner.nextDouble();
        y = scanner.nextDouble();
    }

    public void xuat() {
        System.out.printf("(%.3f; %.3f)", x, y);
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap diem A: ");
        Point2D A = new Point2D();
        A.nhap(scanner);
        System.out.print("Nhap diem B: ");
        Point2D B = new Point2D();
        B.nhap(scanner);
        System.out.print("Nhap vector: ");
        double vectorX = scanner.nextDouble();
        double vectorY = scanner.nextDouble();
        A.diChuyen(vectorX, vectorY);
        B.diChuyen(vectorX, vectorY);
        System.out.print("\nDiem A sau khi di chuyen: ");
        A.xuat();
        System.out.print("\nDiem B sau khi di chuyen: " + B.toString());
        System.out.print("\nKhoang cach giua hai diem A va B la: " + A.tinhKhoangCach(B));
    }
}