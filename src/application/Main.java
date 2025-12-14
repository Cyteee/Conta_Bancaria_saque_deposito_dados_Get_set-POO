import entities.ContaBancaria;

void main() {
    Locale.setDefault(Locale.US);
    Scanner sc = new Scanner(System.in);

    ContaBancaria conta;

    System.out.print("Digite o numero da conta: ");
    int numero = sc.nextInt();
    System.out.print("Digite o nome do titular: ");
    sc.nextLine();
    String titular = sc.nextLine();
    System.out.print("Deseja fazer um deposito inicial (s/n)? ");
    char resposta = sc.next().charAt(0);
    if (resposta == 's'){
        System.out.print("Digite o valor do deposito inicial: ");
        double depositoInicial = sc.nextDouble();
        conta = new ContaBancaria(numero, titular, depositoInicial);
    }
    else {
        conta = new ContaBancaria(numero, titular);
    }

    System.out.println();
    System.out.println("Dados da conta: ");
    System.out.println(conta);

    System.out.println();
    System.out.println("Digite valor do deposito: ");
    double valorDoDeposito = sc.nextDouble();
    conta.deposito(valorDoDeposito);
    System.out.println("Conta atualizada: ");
    System.out.println(conta);

    System.out.println();
    System.out.println("Digite valor do saque: ");
    double valorDoSaque= sc.nextDouble();
    conta.retirar(valorDoSaque);
    System.out.println("Conta atualizada: ");
    System.out.println(conta);

    sc.close();
}
