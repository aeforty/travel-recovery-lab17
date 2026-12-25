import java.awt.*;
import java.math.BigDecimal;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class PortalFrame extends JFrame {
    private static final Color PRIMARY = new Color(15, 76, 92);     // Қою бирюза
    private static final Color ACCENT = new Color(42, 157, 143);    // Теңіз толқыны
    private static final Color BG = new Color(244, 248, 250);       // Ашық фон
    private static final Color CARD = Color.WHITE;
    private static final Color TEXT_DARK = new Color(33, 47, 61);
    private static final Color DANGER = new Color(192, 57, 43);

    public PortalFrame() {
        setTitle("Туристік портал — бағыттар (17-нұсқа)");
        setSize(820, 560);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG);
        setLayout(new BorderLayout(0, 12));

        List<Tour> tours = List.of(
            new Tour("Алтай жотасы", new BigDecimal("120000"), 5, "SUMMER", TourStatus.PLANNED),
            new Tour("Бурабай тур", new BigDecimal("85000"), 3, "SPRING", TourStatus.ACTIVE),
            new Tour("Көлсай көлдері", new BigDecimal("95000"), 4, "SUMMER", TourStatus.PLANNED),
            new Tour("Шымбұлақ демалысы", new BigDecimal("110000"), 2, "WINTER", TourStatus.ARCHIVED),
            new Tour("Шарын шатқалы", new BigDecimal("65000"), 1, "AUTUMN", TourStatus.ACTIVE)
        );
        RouteService service = new RouteService();
        BigDecimal transport = new BigDecimal("25000");
        BigDecimal guide = new BigDecimal("15000");

        // Шапка
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(PRIMARY);
        header.setBorder(new EmptyBorder(16, 22, 16, 22));
        JLabel title = new JLabel("ТУРИСТІК ПОРТАЛ — БАҒЫТТАР");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 20));
        JLabel subtitle = new JLabel("Көлік шығыны: +25 000 тг  •  Гид қызметі: +15 000 тг  •  17-нұсқа");
        subtitle.setForeground(new Color(210, 235, 240));
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 12));
        header.add(title, BorderLayout.NORTH);
        header.add(subtitle, BorderLayout.SOUTH);

        // Іздеу және сүзгі панелі
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        filterPanel.setBackground(CARD);
        filterPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(215, 225, 230)),
            new EmptyBorder(4, 10, 4, 10)
        ));

        JTextField searchField = new JTextField(16);
        searchField.setFont(new Font("SansSerif", Font.PLAIN, 13));
        JComboBox<String> seasonBox = new JComboBox<>(new String[]{"ALL", "SUMMER", "SPRING", "AUTUMN", "WINTER"});
        JButton searchBtn = new JButton("Іздеу");
        searchBtn.setBackground(ACCENT);
        searchBtn.setForeground(Color.WHITE);
        searchBtn.setFocusPainted(false);

        filterPanel.add(new JLabel("Бағыт атауы:"));
        filterPanel.add(searchField);
        filterPanel.add(new JLabel("Маусым:"));
        filterPanel.add(seasonBox);
        filterPanel.add(searchBtn);

        // Кесте
        String[] cols = {"Бағыт атауы", "Маусым", "Күн саны", "Базалық баға (тг)", "Жалпы құны (тг)", "Статус"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(model);
        table.setRowHeight(32);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.getTableHeader().setBackground(PRIMARY);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));
        table.setSelectionBackground(new Color(215, 240, 238));
        table.setSelectionForeground(TEXT_DARK);

        // Статус бағанын түспен ерекшелеу
        table.getColumnModel().getColumn(5).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tbl, Object val, boolean sel, boolean foc, int row, int col) {
                Component c = super.getTableCellRendererComponent(tbl, val, sel, foc, row, col);
                setHorizontalAlignment(CENTER);
                if (!sel) {
                    String st = String.valueOf(val);
                    if ("ACTIVE".equals(st)) c.setForeground(new Color(39, 174, 96));
                    else if ("PLANNED".equals(st)) c.setForeground(new Color(41, 128, 185));
                    else c.setForeground(new Color(127, 140, 141));
                }
                return c;
            }
        });

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(215, 225, 230)));

        // Орталық контейнер
        JPanel center = new JPanel(new BorderLayout(0, 10));
        center.setBackground(BG);
        center.setBorder(new EmptyBorder(0, 18, 0, 18));
        center.add(filterPanel, BorderLayout.NORTH);
        center.add(scroll, BorderLayout.CENTER);

        // Төменгі панель: статус ауыстыру
        JPanel bottom = new JPanel(new BorderLayout(6, 6));
        bottom.setBackground(CARD);
        bottom.setBorder(BorderFactory.createCompoundBorder(
            new EmptyBorder(0, 18, 16, 18),
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(215, 225, 230)),
                new EmptyBorder(10, 14, 10, 14)
            )
        ));

        JComboBox<TourStatus> statusBox = new JComboBox<>(TourStatus.values());
        JButton changeBtn = new JButton("Статус ауыстыру");
        changeBtn.setBackground(PRIMARY);
        changeBtn.setForeground(Color.WHITE);
        changeBtn.setFocusPainted(false);

        JLabel msgLabel = new JLabel("Ереже: PLANNED → ACTIVE / ARCHIVED;  ACTIVE → ARCHIVED;  ARCHIVED күйінен өтуге болмайды.");
        msgLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        msgLabel.setForeground(TEXT_DARK);

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        controls.setBackground(CARD);
        controls.add(new JLabel("Таңдалған турға жаңа статус:"));
        controls.add(statusBox);
        controls.add(changeBtn);

        bottom.add(controls, BorderLayout.NORTH);
        bottom.add(msgLabel, BorderLayout.SOUTH);

        Runnable refresh = () -> {
            String q = searchField.getText().trim();
            String s = (String) seasonBox.getSelectedItem();
            List<Tour> list = q.isEmpty() ? tours : service.searchByTitle(tours, q);
            if (!"ALL".equals(s)) {
                list = service.filterBySeason(list, s);
            }
            model.setRowCount(0);
            for (Tour t : list) {
                BigDecimal total = service.calculateRouteCost(t, transport, guide);
                model.addRow(new Object[]{
                    t.getTitle(), t.getSeason(), t.getDurationDays(), t.getPrice(), total, t.getStatus()
                });
            }
        };

        searchBtn.addActionListener(e -> refresh.run());
        seasonBox.addActionListener(e -> refresh.run());

        changeBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) {
                msgLabel.setForeground(DANGER);
                msgLabel.setText("Алдымен кестеден бір бағытты таңдаңыз.");
                return;
            }
            String titleSelected = (String) model.getValueAt(row, 0);
            Tour target = tours.stream().filter(t -> t.getTitle().equals(titleSelected)).findFirst().orElse(null);
            if (target == null) return;

            TourStatus current = target.getStatus();
            TourStatus next = (TourStatus) statusBox.getSelectedItem();
            if (current == next) {
                msgLabel.setForeground(TEXT_DARK);
                msgLabel.setText(target.getTitle() + " қазірдің өзінде " + next + " күйінде.");
                return;
            }
            if (!current.canTransitionTo(next)) {
                msgLabel.setForeground(DANGER);
                msgLabel.setText("Тыйым салынған өту: " + target.getTitle() + " (" + current + " → " + next + ")");
                return;
            }
            target.setStatus(next);
            msgLabel.setForeground(new Color(39, 174, 96));
            msgLabel.setText("Сәтті жаңартылды: " + target.getTitle() + " (" + current + " → " + next + ")");
            refresh.run();
        });

        add(header, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);
        refresh.run();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PortalFrame().setVisible(true));
    }
}
