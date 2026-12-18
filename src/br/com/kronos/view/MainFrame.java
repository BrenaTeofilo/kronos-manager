package br.com.kronos.view;

import br.com.kronos.dao.AccessDAO;
import br.com.kronos.dao.PaymentDAO;
import br.com.kronos.dao.UserDAO;
import br.com.kronos.model.Access;
import br.com.kronos.model.Payment;
import br.com.kronos.model.User;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class MainFrame extends JFrame {

    private JPanel mainContentPanel;
    private CardLayout cardLayout;

    // Botão de porcentagem de alunos cadastrados
    private JButton btnListLinkHeader;

    // Paleta de Cores do protótipo (Figma)
    private static final Color COLOR_PURPLE_DARK = new Color(38, 12, 102);   // Fundo Roxo Gradiente
    private static final Color COLOR_PURPLE_LIGHT = new Color(76, 20, 190);
    private static final Color COLOR_NAVBAR = new Color(22, 22, 38);        // Topbar Escura
    private static final Color COLOR_ORANGE = new Color(255, 114, 20);       // Botões Laranja
    private static final Color COLOR_BG = new Color(244, 245, 247);         // Fundo de Conteúdo
    private static final Color COLOR_SUCCESS = new Color(16, 185, 129);     // Status Verde

    // DAOs (acesso ao banco)
    private final UserDAO userDao = new UserDAO();
    private final PaymentDAO paymentDao = new PaymentDAO();
    private final AccessDAO accessDao = new AccessDAO();

    private DefaultTableModel usersTableModel;
    private DefaultTableModel paymentsTableModel;
    private DefaultTableModel accessTableModel;

    private JComboBox<String> cbAlunos;                       // combo do Controle Caixa
    private List<User> currentStudents = new ArrayList<>();   // alunos exibidos na tabela

    private JPanel detailPanel;
    private JLabel lblDetailName, lblDetailPass, lblDetailPlan, lblDetailAddress, lblDetailHealth;

    public MainFrame() {
        setTitle("Kronos Manager");
        setSize(1280, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainContentPanel = new JPanel(cardLayout);

        // Registro das Telas
        mainContentPanel.add(createLoginScreen(), "FRAME_1_LOGIN");
        mainContentPanel.add(createInicioScreen(), "FRAME_2_INICIO");
        mainContentPanel.add(createCadastrarAlunoScreen(), "FRAME_4_CAD_ALUNO");
        mainContentPanel.add(createCadastrarFuncionarioScreen(), "FRAME_5_CAD_FUNC");
        mainContentPanel.add(createAlunosCadastradosScreen(), "FRAME_6_LISTA_ALUNOS");
        mainContentPanel.add(createControleCaixaScreen(), "FRAME_PAYMENT_CAIXA");

        add(mainContentPanel);
        cardLayout.show(mainContentPanel, "FRAME_1_LOGIN");
    }

    // =========================================================================
    // 1. FRAME 1: TELA DE LOGIN
    // =========================================================================
    private JPanel createLoginScreen() {
        JPanel panel = new GradientPanel();
        panel.setLayout(new GridBagLayout());

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        card.setPreferredSize(new Dimension(360, 420));

        JLabel lblLogo = new JLabel("🏋️", SwingConstants.CENTER);
        lblLogo.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 48));
        lblLogo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField txtUser = new JTextField("admin");
        txtUser.setMaximumSize(new Dimension(280, 40));

        JPasswordField txtPass = new JPasswordField("1234");
        txtPass.setMaximumSize(new Dimension(280, 40));

        JButton btnEntrar = new JButton("Entrar");
        btnEntrar.setMaximumSize(new Dimension(280, 45));
        btnEntrar.setBackground(COLOR_ORANGE);
        btnEntrar.setForeground(Color.WHITE);
        btnEntrar.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnEntrar.setFocusPainted(false);
        btnEntrar.setAlignmentX(Component.CENTER_ALIGNMENT);

        btnEntrar.addActionListener(e -> cardLayout.show(mainContentPanel, "FRAME_2_INICIO"));

        card.add(lblLogo);
        card.add(Box.createVerticalStrut(30));
        card.add(txtUser);
        card.add(Box.createVerticalStrut(15));
        card.add(txtPass);
        card.add(Box.createVerticalStrut(25));
        card.add(btnEntrar);

        panel.add(card);
        return panel;
    }

    // =========================================================================
    // 2. FRAME 2: TELA INICIAL
    // =========================================================================
    private JPanel createInicioScreen() {
        JPanel panel = new GradientPanel();
        panel.setLayout(new GridBagLayout());

        JPanel container = new JPanel(new GridLayout(1, 4, 20, 20));
        container.setOpaque(false);

        container.add(createMenuButton("Cadastrar Alunos", "👤", e -> cardLayout.show(mainContentPanel, "FRAME_4_CAD_ALUNO")));
        container.add(createMenuButton("Cadastrar Funcionários", "💻", e -> cardLayout.show(mainContentPanel, "FRAME_5_CAD_FUNC")));
        container.add(createMenuButton("Controle Caixa", "💳", e -> {
            refreshAllTables(); // atualiza combo de alunos e histórico de pagamentos
            cardLayout.show(mainContentPanel, "FRAME_PAYMENT_CAIXA");
        }));
        container.add(createMenuButton("Configurações", "⚙️", e -> JOptionPane.showMessageDialog(this, "Módulo de Configurações")));

        panel.add(container);
        return panel;
    }

    private JButton createMenuButton(String title, String icon, java.awt.event.ActionListener action) {
        JButton btn = new JButton("<html><center><font size='6'>" + icon + "</font><br><br><b>" + title + "</b></center></html>");
        btn.setPreferredSize(new Dimension(180, 140));
        btn.setBackground(Color.WHITE);
        btn.setForeground(COLOR_NAVBAR);
        btn.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        btn.setFocusPainted(false);
        btn.addActionListener(action);
        return btn;
    }

    // Barra de Navegação com o botão "Voltar"
    private JPanel createNavbar(String breadcrumbText, String targetPreviousScreen) {
        JPanel nav = new JPanel(new BorderLayout());
        nav.setBackground(COLOR_NAVBAR);
        nav.setPreferredSize(new Dimension(1280, 60));
        nav.setBorder(new EmptyBorder(10, 20, 10, 20));

        JLabel lblBrand = new JLabel("🏋️ Kronos Manager   |   " + breadcrumbText);
        lblBrand.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblBrand.setForeground(Color.WHITE);

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
        rightPanel.setOpaque(false);

        JButton btnNotif = new JButton("🔔");
        btnNotif.setFocusPainted(false);
        btnNotif.addActionListener(e -> showNotificationPopup(btnNotif));

        JLabel lblUser = new JLabel("Brena : Adm");
        lblUser.setForeground(Color.WHITE);

        JButton btnVoltar = new JButton("Voltar ↩");
        btnVoltar.setForeground(Color.WHITE);
        btnVoltar.setContentAreaFilled(false);
        btnVoltar.setBorderPainted(false);
        btnVoltar.setFocusPainted(false);
        btnVoltar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btnVoltar.addActionListener(e -> {
            cardLayout.show(mainContentPanel, targetPreviousScreen);
            mainContentPanel.revalidate();
            mainContentPanel.repaint();
        });

        rightPanel.add(btnNotif);
        rightPanel.add(lblUser);
        rightPanel.add(btnVoltar);

        nav.add(lblBrand, BorderLayout.WEST);
        nav.add(rightPanel, BorderLayout.EAST);
        return nav;
    }

    // =========================================================================
    // 3. FRAME 4: CADASTRO DE ALUNOS
    // =========================================================================
    private JPanel createCadastrarAlunoScreen() {
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(COLOR_BG);

        main.add(createNavbar("Início > Cadastrar Alunos", "FRAME_2_INICIO"), BorderLayout.NORTH);

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(new EmptyBorder(20, 40, 20, 40));
        content.setOpaque(false);

        btnListLinkHeader = new JButton("Alunos Cadastrados  ↑ " + calcularPorcentagemAlunosReal());
        btnListLinkHeader.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnListLinkHeader.setBackground(Color.WHITE);
        btnListLinkHeader.setFocusPainted(false);
        btnListLinkHeader.addActionListener(e -> {
            refreshAllTables(); // Atualiza a tabela ao abrir a tela de listagem
            cardLayout.show(mainContentPanel, "FRAME_6_LISTA_ALUNOS");
        });

        JPanel topButtonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        topButtonPanel.setOpaque(false);
        topButtonPanel.add(btnListLinkHeader);
        content.add(topButtonPanel);
        content.add(Box.createVerticalStrut(15));

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Novo Aluno"),
                BorderFactory.createEmptyBorder(15, 20, 20, 20)
        ));

        JPanel p1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        p1.setOpaque(false);
        JTextField txtNome = new JTextField();
        txtNome.setPreferredSize(new Dimension(420, 35));

        JTextField txtIdade = new JTextField();
        txtIdade.setPreferredSize(new Dimension(140, 35));

        JComboBox<String> cbDef = new JComboBox<>(new String[]{"Selecione", "Não", "Sim"});
        cbDef.setPreferredSize(new Dimension(280, 35));

        p1.add(createCustomFieldGroup("Nome Completo", txtNome));
        p1.add(createCustomFieldGroup("Idade (Opcional)", txtIdade));
        p1.add(createCustomFieldGroup("Deficiência ou doença (Opcional)", cbDef));

        JPanel p2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        p2.setOpaque(false);
        JTextField txtEnd = new JTextField();
        txtEnd.setPreferredSize(new Dimension(590, 35));

        JTextField txtQualDef = new JTextField();
        txtQualDef.setPreferredSize(new Dimension(280, 35));

        p2.add(createCustomFieldGroup("Endereço", txtEnd));
        p2.add(createCustomFieldGroup("Se Sim, qual? (Opcional)", txtQualDef));

        JPanel p3 = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        p3.setOpaque(false);
        JTextField txtBairro = new JTextField();
        txtBairro.setPreferredSize(new Dimension(590, 35));
        p3.add(createCustomFieldGroup("Bairro", txtBairro));

        JPanel p4 = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        p4.setOpaque(false);
        JTextField txtTel = new JTextField();
        txtTel.setPreferredSize(new Dimension(590, 35));
        p4.add(createCustomFieldGroup("Telefone", txtTel));

        JPanel p5 = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        p5.setOpaque(false);
        JComboBox<String> cbPlano = new JComboBox<>(new String[]{"Selecione", "Mensal", "Trimestral", "Anual"});
        cbPlano.setPreferredSize(new Dimension(180, 35));

        JTextField txtValor = new JTextField();
        txtValor.setPreferredSize(new Dimension(180, 35));

        p5.add(createCustomFieldGroup("Plano", cbPlano));
        p5.add(createCustomFieldGroup("Valor", txtValor));

        card.add(p1); card.add(Box.createVerticalStrut(12));
        card.add(p2); card.add(Box.createVerticalStrut(12));
        card.add(p3); card.add(Box.createVerticalStrut(12));
        card.add(p4); card.add(Box.createVerticalStrut(12));
        card.add(p5);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        btnPanel.setOpaque(false);
        JButton btnCancelar = new JButton("Cancelar");
        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setBackground(COLOR_ORANGE);
        btnSalvar.setForeground(Color.WHITE);

        btnCancelar.addActionListener(e -> cardLayout.show(mainContentPanel, "FRAME_2_INICIO"));

        // GRAVAÇÃO NO BANCO MYSQL VIA DAO
        btnSalvar.addActionListener(e -> {
            if (txtNome.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Informe o nome do aluno.", "Atenção", JOptionPane.WARNING_MESSAGE);
                return;
            }

            User u = new User();
            u.setName(txtNome.getText().trim());
            u.setTelephone(txtTel.getText());
            u.setAddress(txtEnd.getText() + " - Bairro: " + txtBairro.getText());
            u.setPlan((String) cbPlano.getSelectedItem());
            u.setType("Aluno");
            u.setPayStatus("Em dia");
            u.setHealthObservations("Deficiência: " + cbDef.getSelectedItem() + " | Qual: " + txtQualDef.getText() + " | Idade: " + txtIdade.getText());
            u.generateStudentPassword();

            userDao.registerUser(u);

            JOptionPane.showMessageDialog(this, "Aluno cadastrado! Senha gerada: " + u.getAccessPassword());

            txtNome.setText("");
            txtIdade.setText("");
            txtEnd.setText("");
            txtBairro.setText("");
            txtTel.setText("");
            txtQualDef.setText("");
            txtValor.setText("");
            cbDef.setSelectedIndex(0);
            cbPlano.setSelectedIndex(0);

            refreshAllTables();
            cardLayout.show(mainContentPanel, "FRAME_6_LISTA_ALUNOS");
        });

        btnPanel.add(btnCancelar);
        btnPanel.add(btnSalvar);

        content.add(card);
        content.add(Box.createVerticalStrut(10));
        content.add(btnPanel);

        main.add(content, BorderLayout.CENTER);
        return main;
    }

    // =========================================================================
    // 4. FRAME 5: CADASTRO DE FUNCIONÁRIOS
    // =========================================================================
    private JPanel createCadastrarFuncionarioScreen() {
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(COLOR_BG);

        main.add(createNavbar("Início > Cadastrar Funcionários", "FRAME_2_INICIO"), BorderLayout.NORTH);

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(new EmptyBorder(20, 40, 20, 40));
        content.setOpaque(false);

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Novo Cadastro"),
                BorderFactory.createEmptyBorder(15, 20, 20, 20)
        ));

        JPanel p1 = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        p1.setOpaque(false);
        JTextField txtNome = new JTextField();
        txtNome.setPreferredSize(new Dimension(420, 35));

        JTextField txtIdade = new JTextField();
        txtIdade.setPreferredSize(new Dimension(140, 35));

        JComboBox<String> cbDef = new JComboBox<>(new String[]{"Selecione", "Não", "Sim"});
        cbDef.setPreferredSize(new Dimension(280, 35));

        p1.add(createCustomFieldGroup("Nome Completo", txtNome));
        p1.add(createCustomFieldGroup("Idade (Opcional)", txtIdade));
        p1.add(createCustomFieldGroup("Deficiência ou doença (Opcional)", cbDef));

        JPanel p2 = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        p2.setOpaque(false);
        JTextField txtEnd = new JTextField();
        txtEnd.setPreferredSize(new Dimension(590, 35));

        JTextField txtQualDef = new JTextField();
        txtQualDef.setPreferredSize(new Dimension(280, 35));

        p2.add(createCustomFieldGroup("Endereço", txtEnd));
        p2.add(createCustomFieldGroup("Se Sim, qual? (Opcional)", txtQualDef));

        JPanel p3 = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        p3.setOpaque(false);
        JTextField txtBairro = new JTextField();
        txtBairro.setPreferredSize(new Dimension(590, 35));
        p3.add(createCustomFieldGroup("Bairro", txtBairro));

        JPanel p4 = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        p4.setOpaque(false);
        JTextField txtTel = new JTextField();
        txtTel.setPreferredSize(new Dimension(590, 35));
        p4.add(createCustomFieldGroup("Telefone", txtTel));

        JPanel p5 = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        p5.setOpaque(false);
        JComboBox<String> cbFuncao = new JComboBox<>(new String[]{"Selecione", "Recepção", "Instrutor", "Gerente"});
        cbFuncao.setPreferredSize(new Dimension(180, 35));

        JTextField txtSenha = new JTextField("Adm003");
        txtSenha.setPreferredSize(new Dimension(180, 35));

        p5.add(createCustomFieldGroup("Função", cbFuncao));
        p5.add(createCustomFieldGroup("Senha de acesso", txtSenha));

        card.add(p1); card.add(Box.createVerticalStrut(12));
        card.add(p2); card.add(Box.createVerticalStrut(12));
        card.add(p3); card.add(Box.createVerticalStrut(12));
        card.add(p4); card.add(Box.createVerticalStrut(12));
        card.add(p5);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        btnPanel.setOpaque(false);
        JButton btnCancelar = new JButton("Cancelar");
        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setBackground(COLOR_ORANGE);
        btnSalvar.setForeground(Color.WHITE);

        btnCancelar.addActionListener(e -> cardLayout.show(mainContentPanel, "FRAME_2_INICIO"));

        btnSalvar.addActionListener(e -> {
            if (txtNome.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Informe o nome do funcionário.", "Atenção", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (cbFuncao.getSelectedIndex() == 0) {
                JOptionPane.showMessageDialog(this, "Selecione a função do funcionário.", "Atenção", JOptionPane.WARNING_MESSAGE);
                return;
            }

            User f = new User();
            f.setName(txtNome.getText().trim());
            f.setTelephone(txtTel.getText());
            f.setAddress(txtEnd.getText());
            f.setType((String) cbFuncao.getSelectedItem());
            f.setAccessPassword(txtSenha.getText());
            f.setPlan("N/A");
            f.setPayStatus("Isento");
            f.setHealthObservations("N/D");

            userDao.registerUser(f); // Salva funcionário no MySQL

            JOptionPane.showMessageDialog(this, "Funcionário cadastrado!");

            txtNome.setText("");
            txtIdade.setText("");
            txtEnd.setText("");
            txtBairro.setText("");
            txtTel.setText("");
            txtQualDef.setText("");
            txtSenha.setText("Adm003");
            cbDef.setSelectedIndex(0);
            cbFuncao.setSelectedIndex(0);

            refreshAllTables();
            cardLayout.show(mainContentPanel, "FRAME_2_INICIO");
        });

        btnPanel.add(btnCancelar);
        btnPanel.add(btnSalvar);

        content.add(card);
        content.add(Box.createVerticalStrut(10));
        content.add(btnPanel);

        main.add(content, BorderLayout.CENTER);
        return main;
    }

    // =========================================================================
    // 5. FRAME 6: LISTA DE ALUNOS COM PAINEL LATERAL (LENDO DO MYSQL)
    // =========================================================================
    private JPanel createAlunosCadastradosScreen() {
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(COLOR_BG);

        main.add(createNavbar("Início > Cadastrar Alunos > Alunos Cadastrados", "FRAME_4_CAD_ALUNO"), BorderLayout.NORTH);

        String[] cols = {"Aluno", "Telefone", "Plano", "Pagamento", "Ações"};
        usersTableModel = new DefaultTableModel(cols, 0);
        JTable table = new JTable(usersTableModel);
        table.setRowHeight(40);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        centerPanel.add(new JScrollPane(table), BorderLayout.CENTER);

        // Histórico de entradas (tabela Access)
        accessTableModel = new DefaultTableModel(new String[]{"ID", "ID Usuário", "Aluno", "Data e hora"}, 0);
        JTable tableAccess = new JTable(accessTableModel);
        JScrollPane spAccess = new JScrollPane(tableAccess);
        spAccess.setPreferredSize(new Dimension(0, 180));
        spAccess.setBorder(BorderFactory.createTitledBorder("Histórico de Entradas"));
        centerPanel.add(spAccess, BorderLayout.SOUTH);

        detailPanel = new JPanel();
        detailPanel.setLayout(new BoxLayout(detailPanel, BoxLayout.Y_AXIS));
        detailPanel.setPreferredSize(new Dimension(320, 700));
        detailPanel.setBackground(Color.WHITE);
        detailPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 1, 0, 0, Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        lblDetailName = new JLabel("Detalhes do Aluno");
        lblDetailName.setFont(new Font("Segoe UI", Font.BOLD, 16));

        lblDetailPass = new JLabel("Senha: N/A");
        lblDetailPlan = new JLabel("Plano: N/A");
        lblDetailAddress = new JLabel("Endereço: N/A");
        lblDetailHealth = new JLabel("Restrições: N/A");

        detailPanel.add(lblDetailName);
        detailPanel.add(Box.createVerticalStrut(20));
        detailPanel.add(new JLabel("Dados de Acesso"));
        detailPanel.add(lblDetailPass);
        detailPanel.add(lblDetailPlan);
        detailPanel.add(Box.createVerticalStrut(20));
        detailPanel.add(new JLabel("Informações Pessoais"));
        detailPanel.add(lblDetailAddress);
        detailPanel.add(lblDetailHealth);

        // Botão que grava a entrada do aluno selecionado na tabela Access
        JButton btnEntrada = new JButton("Registrar Entrada");
        btnEntrada.setBackground(COLOR_ORANGE);
        btnEntrada.setForeground(Color.WHITE);
        btnEntrada.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0 || row >= currentStudents.size()) {
                JOptionPane.showMessageDialog(this, "Selecione um aluno na tabela.", "Atenção", JOptionPane.WARNING_MESSAGE);
                return;
            }
            User student = currentStudents.get(row);

            Access a = new Access();
            a.setUserId(student.getId());
            a.setDateTime(new Date());

            if (accessDao.registerAccess(a)) {
                JOptionPane.showMessageDialog(this, "Entrada de " + student.getName() + " registrada!");
                refreshAllTables();
            } else {
                JOptionPane.showMessageDialog(this, "Não foi possível registrar a entrada.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });
        detailPanel.add(Box.createVerticalStrut(20));
        detailPanel.add(btnEntrada);

        // Usa a lista já carregada (sem consultar o banco a cada clique)
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (!e.getValueIsAdjusting() && row >= 0 && row < currentStudents.size()) {
                User selected = currentStudents.get(row);
                lblDetailName.setText("Detalhes - " + selected.getName());
                lblDetailPass.setText("Senha: " + selected.getAccessPassword());
                lblDetailPlan.setText("Plano: " + selected.getPlan());
                lblDetailAddress.setText("Endereço: " + selected.getAddress());
                lblDetailHealth.setText("Restrições: " + selected.getHealthObservations());
            }
        });

        refreshAllTables();

        main.add(centerPanel, BorderLayout.CENTER);
        main.add(detailPanel, BorderLayout.EAST);
        return main;
    }

    // =========================================================================
    // 6. CONTROLE CAIXA
    // =========================================================================
    private JPanel createControleCaixaScreen() {
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(COLOR_BG);

        main.add(createNavbar("Início > Controle Caixa", "FRAME_2_INICIO"), BorderLayout.NORTH);

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(new EmptyBorder(20, 40, 20, 40));
        content.setOpaque(false);

        JPanel formCard = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 15));
        formCard.setBackground(Color.WHITE);
        formCard.setBorder(BorderFactory.createTitledBorder("Registrar Novo Pagamento Mensal"));

        cbAlunos = new JComboBox<>();

        JTextField txtValor = new JTextField("120.00", 10);
        JButton btnBaixar = new JButton("Baixar Pagamento");
        btnBaixar.setBackground(COLOR_SUCCESS);
        btnBaixar.setForeground(Color.WHITE);

        // GRAVA O PAGAMENTO NA TABELA Payment
        btnBaixar.addActionListener(e -> {
            String selected = (String) cbAlunos.getSelectedItem();
            if (selected == null) {
                JOptionPane.showMessageDialog(this, "Selecione um aluno.", "Atenção", JOptionPane.WARNING_MESSAGE);
                return;
            }

            double value;
            try {
                value = Double.parseDouble(txtValor.getText().trim().replace(",", "."));
                if (value <= 0) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Informe um valor válido, maior que zero.", "Atenção", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int userId = Integer.parseInt(selected.split(" - ")[0]);

            Payment p = new Payment();
            p.setIdUser(userId);
            p.setValue(value);
            p.setDatePayment(new Date());

            if (paymentDao.registerPayment(p)) {
                userDao.updatePayStatus(userId, "Em dia");
                JOptionPane.showMessageDialog(this, "Pagamento registrado com sucesso!");
                refreshAllTables();
            } else {
                JOptionPane.showMessageDialog(this, "Não foi possível registrar o pagamento. Verifique a conexão com o banco.", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        });

        formCard.add(new JLabel("Selecionar Aluno:"));
        formCard.add(cbAlunos);
        formCard.add(new JLabel("Valor Pago (R$):"));
        formCard.add(txtValor);
        formCard.add(btnBaixar);

        String[] cols = {"ID Pagamento", "ID Usuário", "Nome do Aluno", "Valor", "Data"};
        paymentsTableModel = new DefaultTableModel(cols, 0);
        JTable tablePayments = new JTable(paymentsTableModel);

        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createTitledBorder("Histórico de Mensalidades Baixadas"));
        tablePanel.add(new JScrollPane(tablePayments), BorderLayout.CENTER);

        content.add(formCard);
        content.add(Box.createVerticalStrut(15));
        content.add(tablePanel);

        main.add(content, BorderLayout.CENTER);

        refreshAllTables(); // preenche o combo e o histórico ao criar a tela
        return main;
    }

    // =========================================================================
    // MÉTODOS AUXILIARES: Puxam dados reais do Banco de Dados
    // =========================================================================
    private JPanel createCustomFieldGroup(String labelText, JComponent component) {
        JPanel group = new JPanel();
        group.setLayout(new BoxLayout(group, BoxLayout.Y_AXIS));
        group.setOpaque(false);

        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        label.setForeground(new Color(100, 116, 139));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        component.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        component.setAlignmentX(Component.LEFT_ALIGNMENT);

        group.add(label);
        group.add(Box.createVerticalStrut(4));
        group.add(component);

        return group;
    }

    private String calcularPorcentagemAlunosReal() {
        List<User> lista = userDao.listUsers();

        if (lista.isEmpty()) {
            return "0%";
        }

        long totalAlunos = lista.stream()
                .filter(u -> "Aluno".equalsIgnoreCase(u.getType()))
                .count();

        int totalUsuarios = lista.size();
        int porcentagem = (int) Math.round(((double) totalAlunos / totalUsuarios) * 100);

        return porcentagem + "%";
    }

    private void showNotificationPopup(Component comp) {
        JPopupMenu popup = new JPopupMenu();
        popup.add(new JLabel(" Notificações "));
        popup.addSeparator();
        popup.add(new JMenuItem("• Sistema conectado ao MySQL Workbench"));
        popup.show(comp, 0, comp.getHeight());
    }

    // Atualiza todas as tabelas e o combo buscando diretamente do Banco de Dados MySQL
    private void refreshAllTables() {
        List<User> all = userDao.listUsers();

        currentStudents = new ArrayList<>();
        for (User u : all) {
            if ("Aluno".equalsIgnoreCase(u.getType())) {
                currentStudents.add(u);
            }
        }

        if (btnListLinkHeader != null) {
            btnListLinkHeader.setText("Alunos Cadastrados  ↑ " + calcularPorcentagemAlunosReal());
        }

        if (usersTableModel != null) {
            usersTableModel.setRowCount(0);
            for (User u : currentStudents) {
                usersTableModel.addRow(new Object[]{u.getName(), u.getTelephone(), u.getPlan(), u.getPayStatus(), "👁️ ✏️ 🗑️"});
            }
        }

        if (cbAlunos != null) {
            cbAlunos.removeAllItems();
            for (User u : currentStudents) {
                cbAlunos.addItem(u.getId() + " - " + u.getName());
            }
        }

        if (paymentsTableModel != null) {
            paymentsTableModel.setRowCount(0);
            for (Object[] row : paymentDao.listPayments()) {
                paymentsTableModel.addRow(row);
            }
        }

        if (accessTableModel != null) {
            accessTableModel.setRowCount(0);
            for (Object[] row : accessDao.listAccesses()) {
                accessTableModel.addRow(row);
            }
        }
    }

    private static class GradientPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            GradientPaint gp = new GradientPaint(0, 0, COLOR_PURPLE_LIGHT, getWidth(), getHeight(), COLOR_PURPLE_DARK);
            g2d.setPaint(gp);
            g2d.fillRect(0, 0, getWidth(), getHeight());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
