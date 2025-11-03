import java.text.DecimalFormat;
import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        {
            Scanner input = new Scanner(System.in);
            DecimalFormat df = new DecimalFormat("#.###");
            int choix = 0;
            do {
                do {
                    System.out.println("1 : Exercice 1");
                    System.out.println("2 : Exercice 2");
                    System.out.println("3 : Exercice 3");
                    System.out.println("4 : Exercice 4");
                    System.out.println("0 : Quitter le programme");
                    System.out.print("Votre choix : ");
                    choix = input.nextInt();
                } while (choix < 0 || choix > 4);

                switch (choix) {
                    case 1:
                        double nk;
                        double volumeEnM3;
                        int poids;
                        double montant = 50;
                        do {
                            System.out.println("nombre de kilométres : ");
                            nk = input.nextInt();
                        } while (nk <= 0);

                        do {
                            System.out.println(" Volume en m3: ");
                            volumeEnM3 = input.nextDouble();

                        } while (volumeEnM3 <= 0);
                        do {
                            System.out.println("votre poids: ");
                            poids = input.nextInt();
                        } while (poids <= 0);
                        if (poids > 60) {
                            montant = montant + poids * 1;

                        } else if (volumeEnM3 >= 1) {
                            montant = montant + 20;
                        }
                        if (nk > 100) {
                            montant = montant + nk * 0.5;

                        }
                        System.out.println("les frais de port sont de : " + montant);

                        break;
                    case 2:
                        int stade = 150;
                        int recette = 31;
                        int investisement;
                        int aO;

                        System.out.println("Année\trecette\t\tinvestiment");
                        for (int i = 1; i <= 17; i++){






                }

                    case 3:
                        Random random = new Random();
                        int nbordinateur;
                        int utiilisateur=50;
                        nbordinateur = random.nextInt(1,5);




                        break;
                    case 4:
                        int nb;
                        do {
                            System.out.print("nombre de ligne : ");
                            nb = input.nextInt();
                        }while(nb<=0);

                        for (int i = nb; i > 0; i--)
                        {
                            for (int j = 0; j > nb + i; j++) {
                                System.out.print("  ");
                            }


                            for (int j = 0; j < i; j++) {
                                System.out.print(i + " ");
                            }
                            System.out.println();
                        }


                        break;
                    case 0:
                        System.out.println("FIN DU PROGRAMME");
                        break;
                }
            } while (choix != 0);
        }
    }
}