import dao.DeleteDao;
import dao.InsertDao;
import dao.ListDao;
import dao.Update.NameUpdateDao;
import dao.Update.PriceUpdateDao;
import dao.Update.QuantityUpdateDao;
import db.DB;
import entities.Product;

import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Product prod = new Product();

        System.out.println("Bem vindo!");

        int x = 0;

        do {

            Menu.Menu();
            x = sc.nextInt();
            switch (x){
                case 1:
                    sc.nextLine();
                    System.out.print("Digite o nome: ");
                    String name = sc.nextLine();
                    System.out.print("Digite o valor do produto: ");
                    double price = sc.nextDouble();
                    System.out.print("Digite a quantidade: ");
                    int quantity = sc.nextInt();
                    prod = new Product(name, price, quantity);
                    InsertDao.insertDados(prod);
                    break;

                case 2:
                    ListDao.ListDados();
                    System.out.print("Digite o Id para apagar o produto: ");
                    int id = sc.nextInt();
                    DeleteDao.DeleteDados(id);
                    break;
                case 3:
                    System.out.print("Digite qual o id do produto: ");
                    int id2 = sc.nextInt();
                    System.out.println("Digite qual o que voce quer alterar:");
                    System.out.println("1- Nome   2- Preco   3- Quantidade");
                    int op = sc.nextInt();
                    switch (op){
                        case 1:
                            System.out.print("Digite o novo nome: ");
                            String name1 = sc.nextLine();
                            NameUpdateDao.NameUpdate(id2, name1);
                            break;

                        case 2:
                            System.out.print("Digite o novo preco: ");
                            double price2 = sc.nextDouble();
                            PriceUpdateDao.PriceUpdate(id2, price2);
                            break;

                        case 3:
                            System.out.print("Digite a nova quantidade: ");
                            int quantity2 = sc.nextInt();
                            QuantityUpdateDao.QuantityUpdate(id2, quantity2);
                            break;

                        default:
                            System.out.println("Opcao invalida!");
                    }
                    break;

                case 4:
                    ListDao.ListDados();
                    break;

                case 5:
                    break;

                default:
                    break;



            }

        }while (x != 5);


    }
}