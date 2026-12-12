package projetoFinal;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Acoes {

    Scanner input = new Scanner(System.in);


    private final String url = "jdbc:mysql://localhost:3306/ssbank";
    private final String user = "root";
    private final String password = "#ADS_ouvidoria#";

    public void cadastrar() {
        System.out.println("Informe seu nome completo: ");
        String nome = input.nextLine();
        System.out.println("Informe seu CPF sem traço ou pontos: ");
        String cpf = input.nextLine();

        Cliente usuario = new Cliente(nome, cpf);

        String sql = "INSERT INTO cliente (nome, cpf) VALUES (?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getCpf());

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("\nCliente cadastrado com sucesso!");
            }

        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                System.out.println("\nErro: Este CPF já está cadastrado no sistema.");
            } else {
                System.out.println("\nErro ao salvar cliente no banco: " + e.getMessage());
            }
        }
    }

    public void criarConta(){
        System.out.println("Informe o ID do cliente titular da conta: ");
        int clienteId = input.nextInt();
        input.nextLine();

        System.out.println("Escolha o tipo da conta ([1] Corrente | [2] Poupança): ");
        int opcaoTipo = input.nextInt();
        input.nextLine();

        String tipo = (opcaoTipo == 2) ? "POUPANCA" : "CORRENTE";

        int numConta = 100000 + new java.util.Random().nextInt(900000);

        Conta novaConta = new Conta(numConta, tipo, clienteId);

        String sql = "INSERT INTO conta (numConta, tipo, saldo, cliente_id) VALUES (?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, novaConta.getNumConta());
            stmt.setString(2, novaConta.getTipo());
            stmt.setDouble(3, novaConta.getSaldo());
            stmt.setInt(4, novaConta.getClienteId());

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("\nConta criada com sucesso!");
                System.out.println("Número da Conta Gerado: " + numConta);
                System.out.println(novaConta);
            }

        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                System.out.println("\nErro: Número de conta gerado já existe. Tente novamente.");
            } else if (e.getErrorCode() == 1452) {
                System.out.println("\nErro: Nenhum cliente encontrado com o ID " + clienteId + ".");
            } else {
                System.out.println("\nErro ao criar conta: " + e.getMessage());
            }
        }

    }

    public void buscarId() {
        System.out.println("Informe o ID do cliente que deseja buscar: ");
        int idBuscado = input.nextInt();
        input.nextLine();

        String sql = "SELECT id, nome, cpf FROM cliente WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, idBuscado);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt("id");
                    String nome = rs.getString("nome");
                    String cpf = rs.getString("cpf");

                    System.out.println("\n--- Dados do Cliente ---");
                    System.out.println("ID:   " + id);
                    System.out.println("Nome: " + nome);
                    System.out.println("CPF:  " + cpf);
                    System.out.println("------------------------");
                } else {
                    System.out.println("\nNenhum cliente encontrado com o ID: " + idBuscado);
                }
            }

        } catch (SQLException e) {
            System.out.println("\nErro ao buscar cliente no banco: " + e.getMessage());
        }
    }

    public void listar(){

        String sql = "SELECT id, nome, cpf FROM cliente";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("\n========== LISTA DE CLIENTES ==========");
            boolean encontrou = false;

            while (rs.next()) {
                encontrou = true;
                int id = rs.getInt("id");
                String nome = rs.getString("nome");
                String cpf = rs.getString("cpf");

                System.out.printf("ID: %d | Nome: %s | CPF: %s%n", id, nome, cpf);
            }

            if (!encontrou) {
                System.out.println("Nenhum cliente cadastrado no momento.");
            }

            System.out.println("=======================================");

        } catch (SQLException e) {
            System.out.println("\nErro ao listar clientes: " + e.getMessage());
        }

    }

    public void listarContas() {
        String sql = """
            SELECT conta.numConta, conta.tipo, conta.saldo, cliente.nome, cliente.cpf
            FROM conta
            INNER JOIN cliente ON conta.cliente_id = cliente.id
            ORDER BY conta.numConta ASC
            """;

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("\n==================== LISTA DE CONTAS ====================");
            boolean encontrou = false;

            while (rs.next()) {
                encontrou = true;
                int numConta = rs.getInt("numConta");
                String tipo = rs.getString("tipo");
                double saldo = rs.getDouble("saldo");
                String nome = rs.getString("nome");

                System.out.printf("Conta: %d (%s) | Titular: %s | Saldo: R$ %.2f%n",
                        numConta, tipo, nome, saldo);
            }

            if (!encontrou) {
                System.out.println("Nenhuma conta cadastrada no momento.");
            }

            System.out.println("=========================================================");

        } catch (SQLException e) {
            System.out.println("\nErro ao listar contas: " + e.getMessage());
        }
    }

    public void atualizrCliente(){

        System.out.println("Informe o ID do cliente que deseja atualizar: ");
        int id = input.nextInt();
        input.nextLine();

        System.out.println("Informe o novo nome completo: ");
        String novoNome = input.nextLine();

        System.out.println("Informe o novo CPF sem traço ou pontos: ");
        String novoCpf = input.nextLine();

        String sql = "UPDATE cliente SET nome = ?, cpf = ? WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, novoNome);
            stmt.setString(2, novoCpf);
            stmt.setInt(3, id);

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("\nCliente atualizado com sucesso!");
            } else {
                System.out.println("\nNenhum cliente encontrado com o ID: " + id);
            }

        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                System.out.println("\nErro: Este CPF já pertence a outro cliente cadastrado.");
            } else {
                System.out.println("\nErro ao atualizar cliente: " + e.getMessage());
            }
        }

    }

    public void excluirCliente(){
        System.out.println("Informe o ID do cliente que deseja excluir: ");
        int id = input.nextInt();
        input.nextLine();

        System.out.println("Tem certeza que deseja excluir o cliente de ID " + id + "? (S/N): ");
        String confirmacao = input.nextLine();

        if (!confirmacao.equalsIgnoreCase("S")) {
            System.out.println("\nOperação cancelada.");
            return;
        }

        String sql = "DELETE FROM cliente WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("\nCliente excluído com sucesso!");
            } else {
                System.out.println("\nNenhum cliente encontrado com o ID: " + id);
            }

        } catch (SQLException e) {
            System.out.println("\nErro ao excluir cliente: " + e.getMessage());
        }


    }

    public void depositar(){

        System.out.println("Informe o número da conta para depósito: ");
        int numConta = input.nextInt();
        input.nextLine();

        System.out.println("Informe o valor do depósito: R$ ");
        double valor = input.nextDouble();
        input.nextLine();

        if (valor <= 0) {
            System.out.println("\nErro: O valor do depósito deve ser maior que zero.");
            return;
        }

        String sqlUpdate = "UPDATE conta SET saldo = saldo + ? WHERE numConta = ?";
        String sqlSaldo = "SELECT saldo FROM conta WHERE numConta = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmtUpdate = conn.prepareStatement(sqlUpdate)) {

            stmtUpdate.setDouble(1, valor);
            stmtUpdate.setInt(2, numConta);

            int linhasAfetadas = stmtUpdate.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.printf("\nDepósito de R$ %.2f realizado com sucesso na conta %d!%n", valor, numConta);

                // Consulta e exibe o saldo atualizado
                try (PreparedStatement stmtSaldo = conn.prepareStatement(sqlSaldo)) {
                    stmtSaldo.setInt(1, numConta);
                    try (ResultSet rs = stmtSaldo.executeQuery()) {
                        if (rs.next()) {
                            System.out.printf("Novo saldo: R$ %.2f%n", rs.getDouble("saldo"));
                        }
                    }
                }
            } else {
                System.out.println("\nErro: Conta número " + numConta + " não encontrada.");
            }

        } catch (SQLException e) {
            System.out.println("\nErro ao realizar depósito: " + e.getMessage());
        }

    }

    public void sacar(){

        System.out.println("Informe o número da conta para saque: ");
        int numConta = input.nextInt();
        input.nextLine();

        System.out.println("Informe o valor do saque: R$ ");
        double valor = input.nextDouble();
        input.nextLine();

        if (valor <= 0) {
            System.out.println("\nErro: O valor do saque deve ser maior que zero.");
            return;
        }

        String sqlBusca = "SELECT saldo FROM conta WHERE numConta = ?";
        String sqlUpdate = "UPDATE conta SET saldo = saldo - ? WHERE numConta = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmtBusca = conn.prepareStatement(sqlBusca)) {

            stmtBusca.setInt(1, numConta);

            try (ResultSet rs = stmtBusca.executeQuery()) {
                if (rs.next()) {
                    double saldoAtual = rs.getDouble("saldo");

                    if (saldoAtual >= valor) {
                        try (PreparedStatement stmtUpdate = conn.prepareStatement(sqlUpdate)) {
                            stmtUpdate.setDouble(1, valor);
                            stmtUpdate.setInt(2, numConta);
                            stmtUpdate.executeUpdate();

                            double novoSaldo = saldoAtual - valor;
                            System.out.printf("\nSaque de R$ %.2f realizado com sucesso!%n", valor);
                            System.out.printf("Novo saldo: R$ %.2f%n", novoSaldo);
                        }
                    } else {
                        System.out.printf("\nSaldo insuficiente! Saldo atual: R$ %.2f%n", saldoAtual);
                    }
                } else {
                    System.out.println("\nErro: Conta número " + numConta + " não encontrada.");
                }
            }

        } catch (SQLException e) {
            System.out.println("\nErro ao realizar saque: " + e.getMessage());
        }

    }

    public void cosultarSaldo(){

        System.out.println("Informe o número da conta: ");
        int numConta = input.nextInt();
        input.nextLine();
        String sql = """
            SELECT cliente.nome, cliente.cpf, conta.numConta, conta.tipo, conta.saldo
            FROM conta
            INNER JOIN cliente ON conta.cliente_id = cliente.id
            WHERE conta.numConta = ?
            """;

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, numConta);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String nome = rs.getString("nome");
                    String cpf = rs.getString("cpf");
                    String tipo = rs.getString("tipo");
                    double saldo = rs.getDouble("saldo");

                    System.out.println("\n========= EXTRATO / SALDO =========");
                    System.out.println("Titular: " + nome);
                    System.out.println("CPF:     " + cpf);
                    System.out.println("Conta:   " + numConta + " (" + tipo + ")");
                    System.out.printf("Saldo:   R$ %.2f%n", saldo);
                    System.out.println("===================================");
                } else {
                    System.out.println("\nErro: Conta número " + numConta + " não encontrada.");
                }
            }

        } catch (SQLException e) {
            System.out.println("\nErro ao consultar saldo: " + e.getMessage());
        }

    }
}
