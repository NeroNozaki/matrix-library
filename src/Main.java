import runtime.Menu;

import java.util.Scanner;

import matrix.*;
import pagerank.*;

public class Main {
    private static boolean running = true;
    private static final Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        Matrix A = new Matrix(1, 1);
        while (running) {
            System.out.println("Escolha entre exercícios 5-8.");
            System.out.print("> ");
            int n = scanner.nextInt();
            scanner.nextLine();
            switch(n) {
                case 5 -> {
                    A = new Matrix(new double[][]{
                    {0,0,1,0},
                    {1,0,0,0},
                    {1,1,0,0},
                    {0,1,0,0},
                    });
                }

                case 6 -> {
                    A = new Matrix(new double[][]{
                    {0,1,1,0},
                    {0,0,1,0},
                    {1,0,0,1},
                    {1,0,0,0},
                    });
                }

                case 7 -> {
                    A = new Matrix(new double[][]{
                    {0,1,1,1,0},
                    {1,0,0,0,1},
                    {0,0,0,0,1},
                    {0,1,0,0,0},
                    {0,1,1,0,0},
                    });
                }

                case 8 -> {
                    A = new Matrix(new double[][]{
                    {0,1,1,0,1,1,0,0,0,1},
                    {0,0,1,0,0,0,0,0,0,0},
                    {0,0,0,0,0,0,0,0,0,1},
                    {0,1,1,0,0,1,1,0,0,1},
                    {0,0,0,1,0,0,0,0,0,0},
                    {0,1,0,0,0,0,0,0,0,0},
                    {0,0,0,0,0,0,0,0,1,0},
                    {0,0,0,0,0,1,0,0,0,0},
                    {0,1,1,0,0,1,0,1,0,1},
                    {0,0,0,0,0,1,0,0,0,0},
                    });
                }
                default -> System.err.println("operation unsupported.");
            }

            PageRank pg = new PageRank(A);

            int it = pg.calculate();
            System.out.println("hub:\n[\n" + pg.getHub().sort() + "]\n");
            System.out.println("authority:\n[\n" + pg.getAuthority().sort() + "]\n");

            System.out.println("Number of iterations = " + it);
            running = false;
        }
    }

    public static void menu(String[] args) {
        Menu.main(args);
    }
}
