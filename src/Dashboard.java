import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.border.Border;

public class Dashboard extends JFrame
{
    // =====================================================
    // COLORS / CONSTANTS
    // =====================================================

    private static final Color BG_COLOR = new Color(244, 247, 254);
    private static final Color TEXT_DARK = new Color(35, 45, 70);
    private static final Color TEXT_MUTED = new Color(100, 110, 135);

    private static final String[] CATEGORIES =
    {
        "Nature", "Temple", "Historical", "Wildlife", "Beaches",
        "Mountains", "Waterfalls", "Lakes", "Adventure", "Forts",
        "Caves", "Museums", "Culture", "Food", "Islands",
        "Desert", "Gardens"
    };

    // {accent, soft background}
    private static final Color[][] PALETTE =
    {
        { new Color(52, 120, 246), new Color(225, 236, 255) },
        { new Color(0, 168, 120), new Color(220, 247, 238) },
        { new Color(245, 140, 20), new Color(255, 240, 218) },
        { new Color(150, 80, 220), new Color(242, 230, 255) },
        { new Color(232, 70, 130), new Color(255, 230, 240) },
        { new Color(0, 150, 180), new Color(218, 244, 250) }
    };

    private static final boolean HAS_EMOJI_FONT;
    private static final boolean HAS_SEGOE;

    static
    {
        boolean e = false;
        boolean s = false;
        String[] names = GraphicsEnvironment
            .getLocalGraphicsEnvironment()
            .getAvailableFontFamilyNames();
        for(String n : names)
        {
            if(n.equals("Segoe UI Emoji")) e = true;
            if(n.equals("Segoe UI")) s = true;
        }
        HAS_EMOJI_FONT = e;
        HAS_SEGOE = s;
    }

    // Font that can show emoji + text together
    private static Font ef(int style, int size)
    {
        return new Font(HAS_EMOJI_FONT ? "Segoe UI Emoji" : "Dialog", style, size);
    }

    // Normal text font
    private static Font tf(int style, int size)
    {
        return new Font(HAS_SEGOE ? "Segoe UI" : "Dialog", style, size);
    }

    private static String hex(Color c)
    {
        return String.format("#%02x%02x%02x", c.getRed(), c.getGreen(), c.getBlue());
    }

    private static String money(double v)
    {
        return "Rs. " + String.format("%,.0f", v);
    }

    private static String esc(String s)
    {
        if(s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    private static String toHtml(String s)
    {
        return esc(s).replace("\r", "").replace("\n", "<br>").replace("  ", "&nbsp; ");
    }

    private static JLabel label(String text, Font f, Color c)
    {
        JLabel l = new JLabel(text);
        l.setFont(f);
        l.setForeground(c);
        return l;
    }

    private static String catEmoji(String c)
    {
        String s = (c == null) ? "" : c.toLowerCase();
        if(s.contains("beach")) return "\uD83C\uDFD6\uFE0F";
        if(s.contains("temple")) return "\uD83D\uDED5";
        if(s.contains("histor")) return "\uD83C\uDFDB\uFE0F";
        if(s.contains("wild")) return "\uD83E\uDD81";
        if(s.contains("mountain")) return "\u26F0\uFE0F";
        if(s.contains("waterfall")) return "\uD83D\uDCA6";
        if(s.contains("lake")) return "\uD83C\uDFDE\uFE0F";
        if(s.contains("advent")) return "\uD83E\uDDD7";
        if(s.contains("fort")) return "\uD83C\uDFF0";
        if(s.contains("cave")) return "\uD83D\uDD73\uFE0F";
        if(s.contains("museum")) return "\uD83D\uDDBC\uFE0F";
        if(s.contains("cultur")) return "\uD83C\uDFAD";
        if(s.contains("food")) return "\uD83C\uDF5B";
        if(s.contains("island")) return "\uD83C\uDFDD\uFE0F";
        if(s.contains("desert")) return "\uD83D\uDC2A";
        if(s.contains("garden")) return "\uD83C\uDF3A";
        if(s.contains("city")) return "\uD83C\uDFD9\uFE0F";
        if(s.contains("nature")) return "\uD83C\uDF3F";
        return "\uD83D\uDCCD";
    }

    // =====================================================
    // CUSTOM UI COMPONENTS
    // =====================================================

    // Rounded panel with optional gradient and shadow
    private static class RoundedPanel extends JPanel
    {
        private Color c1;
        private Color c2;
        private int arc;
        private boolean shadow;
        private boolean hover = false;

        RoundedPanel(Color c1, Color c2, int arc, boolean shadow)
        {
            this.c1 = c1;
            this.c2 = c2;
            this.arc = arc;
            this.shadow = shadow;
            setOpaque(false);
        }

        void setHover(boolean h)
        {
            hover = h;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g)
        {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth();
            int h = getHeight();
            int off = shadow ? 6 : 0;
            if(shadow)
            {
                for(int i = 0; i < 6; i++)
                {
                    int alpha = hover ? 22 - i * 3 : 14 - i * 2;
                    if(alpha < 1) alpha = 1;
                    g2.setColor(new Color(40, 60, 120, alpha));
                    g2.fillRoundRect(i, i + 2, w - i * 2, h - i * 2 - 2, arc, arc);
                }
            }
            int bw = w - off;
            int bh = h - off;
            if(c2 != null)
            {
                g2.setPaint(new GradientPaint(0, 0, c1, bw, bh, c2));
            }
            else
            {
                g2.setColor(c1);
            }
            int y = shadow ? (hover ? 0 : 2) : 0;
            g2.fillRoundRect(0, y, bw, bh, arc, arc);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // Vertical gradient panel (sidebar)
    private static class GradientPanel extends JPanel
    {
        private Color top;
        private Color bottom;

        GradientPanel(Color top, Color bottom)
        {
            this.top = top;
            this.bottom = bottom;
        }

        @Override
        protected void paintComponent(Graphics g)
        {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setPaint(new GradientPaint(0, 0, top, 0, getHeight(), bottom));
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.dispose();
        }
    }

    // Colored circle (icon background)
    private static class CirclePanel extends JPanel
    {
        private Color color;

        CirclePanel(Color color)
        {
            this.color = color;
            setOpaque(false);
            setPreferredSize(new Dimension(64, 64));
        }

        @Override
        protected void paintComponent(Graphics g)
        {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.fillOval(0, 0, getWidth() - 1, getHeight() - 1);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // Panel that always matches the scroll pane width
    private static class WidthPanel extends JPanel implements Scrollable
    {
        WidthPanel()
        {
            setOpaque(false);
        }

        public Dimension getPreferredScrollableViewportSize()
        {
            return getPreferredSize();
        }

        public int getScrollableUnitIncrement(Rectangle r, int o, int d)
        {
            return 24;
        }

        public int getScrollableBlockIncrement(Rectangle r, int o, int d)
        {
            return 140;
        }

        public boolean getScrollableTracksViewportWidth()
        {
            return true;
        }

        public boolean getScrollableTracksViewportHeight()
        {
            return false;
        }
    }

    // Rounded border for text fields
    private static class RoundBorder implements Border
    {
        private Color color;
        private int radius;

        RoundBorder(Color color, int radius)
        {
            this.color = color;
            this.radius = radius;
        }

        public void paintBorder(Component c, Graphics g, int x, int y, int w, int h)
        {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.setStroke(new BasicStroke(1.6f));
            g2.drawRoundRect(x + 1, y + 1, w - 3, h - 3, radius, radius);
            g2.dispose();
        }

        public Insets getBorderInsets(Component c)
        {
            return new Insets(2, 2, 2, 2);
        }

        public boolean isBorderOpaque()
        {
            return false;
        }
    }

    // Gradient pill button
    private static class GradButton extends JButton
    {
        private Color c1;
        private Color c2;

        GradButton(String text, Color c1, Color c2, int fontSize)
        {
            super(text);
            this.c1 = c1;
            this.c2 = c2;
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setOpaque(false);
            setRolloverEnabled(true);
            setForeground(Color.WHITE);
            setFont(ef(Font.BOLD, fontSize));
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setBorder(BorderFactory.createEmptyBorder(11, 24, 11, 24));
        }

        @Override
        protected void paintComponent(Graphics g)
        {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Color a = c1;
            Color b = c2;
            if(getModel().isPressed())
            {
                a = a.darker();
                b = b.darker();
            }
            else if(getModel().isRollover())
            {
                a = a.brighter();
                b = b.brighter();
            }
            g2.setPaint(new GradientPaint(0, 0, a, getWidth(), getHeight(), b));
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 24, 24);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // Sidebar menu button
    private static class NavButton extends JButton
    {
        private boolean active = false;

        NavButton(String text)
        {
            super(text);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setOpaque(false);
            setRolloverEnabled(true);
            setHorizontalAlignment(SwingConstants.LEFT);
            setFont(ef(Font.BOLD, 15));
            setForeground(new Color(205, 212, 245));
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 10));
        }

        void setActive(boolean a)
        {
            active = a;
            setForeground(a ? Color.WHITE : new Color(205, 212, 245));
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g)
        {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            if(active)
            {
                g2.setPaint(new GradientPaint(0, 0, new Color(255, 255, 255, 80),
                    getWidth(), 0, new Color(255, 255, 255, 25)));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
                g2.setColor(new Color(255, 205, 80));
                g2.fillRoundRect(0, 9, 5, getHeight() - 18, 5, 5);
            }
            else if(getModel().isRollover())
            {
                g2.setColor(new Color(255, 255, 255, 30));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
            }
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // Thin progress bar for budget usage
    private static class BudgetBar extends JPanel
    {
        private double ratio;
        private Color fill;

        BudgetBar(double ratio, Color fill)
        {
            this.ratio = ratio;
            this.fill = fill;
            setOpaque(false);
            setPreferredSize(new Dimension(100, 14));
        }

        @Override
        protected void paintComponent(Graphics g)
        {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int h = getHeight();
            g2.setColor(new Color(255, 255, 255, 70));
            g2.fillRoundRect(0, 0, getWidth(), h, h, h);
            int w = (int) Math.round(getWidth() * Math.min(1.0, Math.max(0.02, ratio)));
            g2.setColor(fill);
            g2.fillRoundRect(0, 0, w, h, h, h);
            g2.dispose();
        }
    }

    // =====================================================
    // FIELDS
    // =====================================================

    private JPanel contentPanel;
    private NavButton[] navButtons;

    private AIAssistant aiAssistant;
    private RecommendationEngine engine;

    private Trip trip;

    private JPanel chatPanel;
    private JScrollPane chatScroll;
    private JTextField chatInput;

    private JComboBox<String> destinationBox;
    private JComboBox<String> categoryBox;

    private JTextField daysField;
    private JTextField travelersField;
    private JTextField budgetField;

    // =====================================================
    // CONSTRUCTOR
    // =====================================================

    public Dashboard()
    {
        aiAssistant = new AIAssistant();
        engine = new RecommendationEngine();

        setTitle("AI Trip Planner");
        setSize(1280, 780);
        setMinimumSize(new Dimension(1050, 680));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        createSidebar();

        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(BG_COLOR);
        add(contentPanel, BorderLayout.CENTER);

        showDashboard();

        setVisible(true);
    }

    // =====================================================
    // SIDEBAR
    // =====================================================

    private void createSidebar()
    {
        GradientPanel sidebar = new GradientPanel(new Color(26, 34, 92), new Color(92, 48, 152));
        sidebar.setLayout(new BorderLayout());
        sidebar.setPreferredSize(new Dimension(250, 0));

        // ---------- TITLE ----------
        JPanel titleBox = new JPanel();
        titleBox.setOpaque(false);
        titleBox.setLayout(new BoxLayout(titleBox, BoxLayout.Y_AXIS));
        titleBox.setBorder(BorderFactory.createEmptyBorder(30, 10, 22, 10));

        JLabel plane = label("\u2708\uFE0F", ef(Font.PLAIN, 46), Color.WHITE);
        plane.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel t1 = label("AI TRIP PLANNER", tf(Font.BOLD, 22), Color.WHITE);
        t1.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel t2 = label("Smart travel, simplified", tf(Font.PLAIN, 12), new Color(200, 205, 240));
        t2.setAlignmentX(Component.CENTER_ALIGNMENT);

        titleBox.add(plane);
        titleBox.add(Box.createVerticalStrut(6));
        titleBox.add(t1);
        titleBox.add(Box.createVerticalStrut(3));
        titleBox.add(t2);
        sidebar.add(titleBox, BorderLayout.NORTH);

        // ---------- MENU ----------
        JPanel menu = new JPanel();
        menu.setOpaque(false);
        menu.setLayout(new BoxLayout(menu, BoxLayout.Y_AXIS));
        menu.setBorder(BorderFactory.createEmptyBorder(6, 16, 10, 16));

        String[] labels =
        {
            "\uD83C\uDFE0   Dashboard",
            "\uD83E\uDDF3   Plan My Trip",
            "\uD83D\uDDFA\uFE0F   Recommendations",
            "\uD83D\uDCB0   Budget",
            "\uD83D\uDCC5   Itinerary",
            "\uD83E\uDD16   AI Assistant"
        };

        navButtons = new NavButton[labels.length];

        for(int i = 0; i < labels.length; i++)
        {
            final int idx = i;
            navButtons[i] = new NavButton(labels[i]);
            navButtons[i].setAlignmentX(Component.CENTER_ALIGNMENT);
            navButtons[i].setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
            navButtons[i].setPreferredSize(new Dimension(200, 48));
            navButtons[i].addActionListener(e -> openScreen(idx));
            menu.add(navButtons[i]);
            menu.add(Box.createVerticalStrut(8));
        }

        sidebar.add(menu, BorderLayout.CENTER);

        // ---------- EXIT ----------
        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);
        bottom.setBorder(BorderFactory.createEmptyBorder(10, 20, 26, 20));

        GradButton exit = new GradButton("\uD83D\uDEAA   Exit",
            new Color(235, 70, 95), new Color(250, 125, 90), 15);
        exit.addActionListener(e ->
        {
            int choice = JOptionPane.showConfirmDialog(
                this,
                messagePanel("\uD83D\uDC4B", "Leaving already?", "Do you want to exit AI Trip Planner?"),
                "Exit",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.PLAIN_MESSAGE
            );
            if(choice == JOptionPane.YES_OPTION)
            {
                System.exit(0);
            }
        });
        bottom.add(exit, BorderLayout.CENTER);

        sidebar.add(bottom, BorderLayout.SOUTH);

        add(sidebar, BorderLayout.WEST);
    }

    private void openScreen(int i)
    {
        switch(i)
        {
            case 0: showDashboard(); break;
            case 1: showPlanTrip(); break;
            case 2: showRecommendations(); break;
            case 3: showBudget(); break;
            case 4: showItinerary(); break;
            default: showAIAssistant(); break;
        }
    }

    private void setActive(int index)
    {
        if(navButtons == null) return;
        for(int i = 0; i < navButtons.length; i++)
        {
            navButtons[i].setActive(i == index);
        }
    }

    // =====================================================
    // SHARED HELPERS
    // =====================================================

    private void clearContent()
    {
        contentPanel.removeAll();
        contentPanel.setLayout(new BorderLayout());
        contentPanel.setBackground(BG_COLOR);
    }

    private void refresh()
    {
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    // Colorful gradient header for every screen
    private JPanel createHeader(String emoji, String title, String subtitle, Color c1, Color c2)
    {
        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setBackground(BG_COLOR);
        wrap.setBorder(BorderFactory.createEmptyBorder(22, 28, 0, 28));

        RoundedPanel bar = new RoundedPanel(c1, c2, 28, true);
        bar.setLayout(new BorderLayout(18, 0));
        bar.setBorder(BorderFactory.createEmptyBorder(16, 26, 24, 26));

        JLabel icon = label(emoji, ef(Font.PLAIN, 40), Color.WHITE);

        JPanel text = new JPanel(new GridLayout(2, 1, 0, 2));
        text.setOpaque(false);
        text.add(label(title, tf(Font.BOLD, 26), Color.WHITE));
        text.add(label(subtitle, ef(Font.PLAIN, 14), new Color(238, 242, 255)));

        bar.add(icon, BorderLayout.WEST);
        bar.add(text, BorderLayout.CENTER);
        wrap.add(bar, BorderLayout.CENTER);
        return wrap;
    }

    private JScrollPane makeScroll(Component view)
    {
        JScrollPane sp = new JScrollPane(view);
        sp.setBorder(BorderFactory.createEmptyBorder());
        sp.setOpaque(false);
        sp.getViewport().setOpaque(false);
        sp.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        sp.getVerticalScrollBar().setUnitIncrement(18);
        return sp;
    }

    private WidthPanel holder(JPanel inner)
    {
        WidthPanel w = new WidthPanel();
        w.setLayout(new BorderLayout());
        w.setBorder(BorderFactory.createEmptyBorder(18, 28, 24, 28));
        w.add(inner, BorderLayout.NORTH);
        return w;
    }

    private JPanel verticalBox()
    {
        JPanel p = new JPanel();
        p.setOpaque(false);
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        return p;
    }

    private JPanel chip(String text, Color bg, Color fg)
    {
        RoundedPanel chip = new RoundedPanel(bg, null, 16, false);
        chip.setLayout(new BorderLayout());
        JLabel l = label(text, ef(Font.BOLD, 12), fg);
        l.setHorizontalAlignment(SwingConstants.CENTER);
        l.setBorder(BorderFactory.createEmptyBorder(4, 12, 4, 12));
        chip.add(l, BorderLayout.CENTER);
        return chip;
    }

    // Chips in rows of N (a single FlowLayout does not wrap inside scroll panes)
    private JPanel chipRows(ArrayList<JPanel> chips, int perRow)
    {
        JPanel box = verticalBox();
        JPanel row = null;
        for(int i = 0; i < chips.size(); i++)
        {
            if(i % perRow == 0)
            {
                row = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
                row.setOpaque(false);
                row.setAlignmentX(Component.LEFT_ALIGNMENT);
                box.add(row);
            }
            row.add(chips.get(i));
        }
        return box;
    }

    private JPanel messagePanel(String emoji, String heading, String body)
    {
        JPanel p = new JPanel(new BorderLayout(18, 0));
        p.setBackground(Color.WHITE);
        p.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 14));

        JLabel icon = label(emoji, ef(Font.PLAIN, 42), new Color(52, 120, 246));
        icon.setVerticalAlignment(SwingConstants.TOP);

        JLabel text = new JLabel(
            "<html><body style='width:300px'>"
            + "<b style='font-size:15px;color:" + hex(TEXT_DARK) + "'>" + esc(heading) + "</b><br><br>"
            + "<span style='color:" + hex(TEXT_MUTED) + "'>" + toHtml(body) + "</span>"
            + "</body></html>"
        );
        text.setFont(ef(Font.PLAIN, 14));
        text.setVerticalAlignment(SwingConstants.TOP);

        p.add(icon, BorderLayout.WEST);
        p.add(text, BorderLayout.CENTER);
        return p;
    }

    private void showMessage(String emoji, String heading, String body)
    {
        JOptionPane.showMessageDialog(
            this,
            messagePanel(emoji, heading, body),
            "AI Trip Planner",
            JOptionPane.PLAIN_MESSAGE
        );
    }

    private JPanel createEmptyState(String emoji, String title, String text, String buttonText, Runnable action, Color c1, Color c2)
    {
        JPanel outer = new JPanel(new GridBagLayout());
        outer.setBackground(BG_COLOR);

        RoundedPanel card = new RoundedPanel(Color.WHITE, null, 30, true);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(34, 60, 44, 60));

        JLabel icon = label(emoji, ef(Font.PLAIN, 64), c1);
        icon.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel t = label(title, tf(Font.BOLD, 24), TEXT_DARK);
        t.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel d = label("<html><div style='text-align:center;width:340px'>" + toHtml(text) + "</div></html>",
            ef(Font.PLAIN, 15), TEXT_MUTED);
        d.setAlignmentX(Component.CENTER_ALIGNMENT);

        GradButton b = new GradButton(buttonText, c1, c2, 16);
        b.setAlignmentX(Component.CENTER_ALIGNMENT);
        b.addActionListener(e -> action.run());

        card.add(icon);
        card.add(Box.createVerticalStrut(12));
        card.add(t);
        card.add(Box.createVerticalStrut(10));
        card.add(d);
        card.add(Box.createVerticalStrut(22));
        card.add(b);

        outer.add(card);
        return outer;
    }

    private void styleField(JTextField f)
    {
        f.setFont(tf(Font.PLAIN, 16));
        f.setForeground(TEXT_DARK);
        f.setBackground(Color.WHITE);
        f.setCaretColor(new Color(52, 120, 246));
        f.setBorder(BorderFactory.createCompoundBorder(
            new RoundBorder(new Color(190, 205, 235), 16),
            BorderFactory.createEmptyBorder(8, 14, 8, 14)
        ));
        f.setPreferredSize(new Dimension(100, 44));
    }

    private void styleCombo(JComboBox<String> box, boolean emojiItems)
    {
        box.setFont(tf(Font.PLAIN, 16));
        box.setBackground(Color.WHITE);
        box.setPreferredSize(new Dimension(100, 44));
        if(emojiItems)
        {
            box.setRenderer(new DefaultListCellRenderer()
            {
                @Override
                public Component getListCellRendererComponent(JList<?> list, Object value,
                    int index, boolean isSelected, boolean cellHasFocus)
                {
                    JLabel l = (JLabel) super.getListCellRendererComponent(
                        list, value, index, isSelected, cellHasFocus);
                    l.setText(catEmoji(String.valueOf(value)) + "  " + value);
                    l.setFont(ef(Font.PLAIN, 16));
                    l.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
                    return l;
                }
            });
        }
    }

    private JLabel fieldLabel(String text)
    {
        return label(text, ef(Font.BOLD, 15), TEXT_DARK);
    }

    // =====================================================
    // DASHBOARD
    // =====================================================

    private void showDashboard()
    {
        clearContent();
        setActive(0);

        JPanel page = new JPanel();
        page.setBackground(BG_COLOR);
        page.setLayout(new BorderLayout(0, 18));
        page.setBorder(BorderFactory.createEmptyBorder(22, 28, 22, 28));

        JPanel top = new JPanel();
        top.setOpaque(false);
        top.setLayout(new BorderLayout(0, 16));
        top.add(createHero(), BorderLayout.NORTH);
        top.add(createStatsRow(), BorderLayout.CENTER);
        page.add(top, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(2, 2, 20, 20));
        grid.setOpaque(false);

        grid.add(createFeatureCard("\uD83E\uDDF3", "Plan Your Trip",
            "Create a personalized travel plan based on destination, budget and days.",
            0, () -> showPlanTrip()));

        grid.add(createFeatureCard("\uD83D\uDDFA\uFE0F", "Smart Recommendations",
            "Get destinations according to your selected travel category.",
            1, () -> showRecommendations()));

        grid.add(createFeatureCard("\uD83D\uDCB0", "Smart Budget",
            "Estimate hotel, food, travel and activity expenses in seconds.",
            2, () -> showBudget()));

        grid.add(createFeatureCard("\uD83E\uDD16", "AI Travel Assistant",
            "Ask about destinations, history, food, safety and travel tips.",
            3, () -> showAIAssistant()));

        page.add(grid, BorderLayout.CENTER);

        RoundedPanel tip = new RoundedPanel(new Color(255, 248, 225), null, 18, false);
        tip.setLayout(new BorderLayout());
        tip.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));
        tip.add(label(
            "\uD83D\uDCA1  Tip: Start with \"Plan My Trip\", then check Budget and Itinerary for a complete plan!",
            ef(Font.PLAIN, 14), new Color(120, 85, 10)), BorderLayout.CENTER);
        page.add(tip, BorderLayout.SOUTH);

        contentPanel.add(page, BorderLayout.CENTER);
        refresh();
    }

    private JPanel createHero()
    {
        RoundedPanel hero = new RoundedPanel(new Color(40, 90, 230), new Color(160, 70, 220), 28, true);
        hero.setLayout(new BorderLayout());
        hero.setBorder(BorderFactory.createEmptyBorder(22, 30, 28, 30));
        hero.setPreferredSize(new Dimension(0, 130));

        JPanel left = new JPanel();
        left.setOpaque(false);
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));

        left.add(label("\uD83D\uDC4B  Welcome, Traveler!", ef(Font.BOLD, 28), Color.WHITE));
        left.add(Box.createVerticalStrut(8));
        left.add(label("Where would you like to go next? Let AI plan your perfect journey.",
            tf(Font.PLAIN, 15), new Color(235, 240, 255)));

        hero.add(left, BorderLayout.CENTER);
        hero.add(label("\u2708\uFE0F", ef(Font.PLAIN, 56), Color.WHITE), BorderLayout.EAST);
        return hero;
    }

    private JPanel createStatsRow()
    {
        JPanel row = new JPanel(new GridLayout(1, 4, 16, 0));
        row.setOpaque(false);
        row.setPreferredSize(new Dimension(0, 78));

        int places = 0;
        try
        {
            places = engine.getAllPlaces().size();
        }
        catch(Exception ex)
        {
            places = 0;
        }

        row.add(createStat("\uD83C\uDF0D", String.valueOf(places), "Destinations", new Color(225, 236, 255), new Color(35, 90, 200)));
        row.add(createStat("\uD83C\uDFF7\uFE0F", String.valueOf(CATEGORIES.length), "Categories", new Color(220, 247, 238), new Color(0, 130, 95)));
        row.add(createStat("\uD83E\uDD16", "24x7", "AI Assistant", new Color(242, 230, 255), new Color(120, 55, 190)));
        row.add(createStat("\uD83D\uDCC5", "Smart", "Itinerary", new Color(255, 240, 218), new Color(200, 105, 0)));
        return row;
    }

    private JPanel createStat(String emoji, String value, String text, Color bg, Color fg)
    {
        RoundedPanel p = new RoundedPanel(bg, null, 20, false);
        p.setLayout(new BorderLayout(12, 0));
        p.setBorder(BorderFactory.createEmptyBorder(10, 16, 10, 16));

        JPanel t = new JPanel(new GridLayout(2, 1));
        t.setOpaque(false);
        t.add(label(value, tf(Font.BOLD, 20), fg));
        t.add(label(text, tf(Font.PLAIN, 13), TEXT_MUTED));

        p.add(label(emoji, ef(Font.PLAIN, 28), fg), BorderLayout.WEST);
        p.add(t, BorderLayout.CENTER);
        return p;
    }

    private JPanel createFeatureCard(String emoji, String heading, String description, int palette, Runnable action)
    {
        Color accent = PALETTE[palette][0];
        Color soft = PALETTE[palette][1];
        Color accent2 = accent.brighter();

        RoundedPanel card = new RoundedPanel(Color.WHITE, null, 26, true);
        card.setLayout(new BorderLayout(18, 0));
        card.setBorder(BorderFactory.createEmptyBorder(22, 24, 28, 24));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));

        CirclePanel circle = new CirclePanel(soft);
        circle.setLayout(new GridBagLayout());
        circle.add(label(emoji, ef(Font.PLAIN, 30), accent));

        JPanel iconWrap = new JPanel(new BorderLayout());
        iconWrap.setOpaque(false);
        iconWrap.add(circle, BorderLayout.NORTH);

        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        JLabel title = label(heading, tf(Font.BOLD, 20), accent);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel desc = label("<html><body style='width:230px'>" + esc(description) + "</body></html>",
            tf(Font.PLAIN, 14), TEXT_MUTED);
        desc.setAlignmentX(Component.LEFT_ALIGNMENT);

        RoundedPanel btn = new RoundedPanel(accent, accent2, 16, false);
        btn.setLayout(new GridBagLayout());
        btn.setPreferredSize(new Dimension(130, 34));
        btn.setMaximumSize(new Dimension(130, 34));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.add(label("Open  \u2192", ef(Font.BOLD, 14), Color.WHITE));

        center.add(title);
        center.add(Box.createVerticalStrut(8));
        center.add(desc);
        center.add(Box.createVerticalGlue());
        center.add(Box.createVerticalStrut(12));
        center.add(btn);

        card.add(iconWrap, BorderLayout.WEST);
        card.add(center, BorderLayout.CENTER);

        MouseAdapter ma = new MouseAdapter()
        {
            @Override
            public void mouseEntered(MouseEvent e)
            {
                card.setHover(true);
            }

            @Override
            public void mouseExited(MouseEvent e)
            {
                Point p = SwingUtilities.convertPoint((Component) e.getSource(), e.getPoint(), card);
                if(!card.contains(p))
                {
                    card.setHover(false);
                }
            }

            @Override
            public void mouseClicked(MouseEvent e)
            {
                action.run();
            }
        };
        addMouseToAll(card, ma);

        return card;
    }

    private void addMouseToAll(Component c, MouseAdapter ma)
    {
        c.addMouseListener(ma);
        if(c instanceof Container)
        {
            for(Component child : ((Container) c).getComponents())
            {
                addMouseToAll(child, ma);
            }
        }
    }

    // =====================================================
    // PLAN MY TRIP
    // =====================================================

    private void showPlanTrip()
    {
        clearContent();
        setActive(1);

        contentPanel.add(
            createHeader("\uD83E\uDDF3", "Plan My Trip",
                "Tell us your destination, days and budget - we will do the rest",
                new Color(40, 100, 235), new Color(0, 175, 215)),
            BorderLayout.NORTH
        );

        RoundedPanel form = new RoundedPanel(Color.WHITE, null, 28, true);
        form.setLayout(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(28, 34, 36, 34));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        gbc.anchor = GridBagConstraints.NORTH;

        // ---------- DESTINATION ----------
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        form.add(fieldLabel("\uD83D\uDCCD  Destination"), gbc);

        destinationBox = new JComboBox<>();
        destinationBox.setEditable(true);
        styleCombo(destinationBox, false);
        loadDestinations();
        gbc.gridy = 1;
        form.add(destinationBox, gbc);

        // ---------- CATEGORY ----------
        gbc.gridx = 2; gbc.gridy = 0; gbc.gridwidth = 1;
        form.add(fieldLabel("\uD83C\uDFF7\uFE0F  Travel Type / Category"), gbc);

        categoryBox = new JComboBox<>(CATEGORIES);
        styleCombo(categoryBox, true);
        gbc.gridy = 1;
        form.add(categoryBox, gbc);

        // ---------- DAYS ----------
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 1;
        form.add(fieldLabel("\uD83D\uDCC6  Number of Days"), gbc);

        daysField = new JTextField();
        styleField(daysField);
        gbc.gridy = 3;
        form.add(daysField, gbc);

        // ---------- TRAVELLERS ----------
        gbc.gridx = 1; gbc.gridy = 2;
        form.add(fieldLabel("\uD83D\uDC65  Number of Travellers"), gbc);

        travelersField = new JTextField();
        styleField(travelersField);
        gbc.gridy = 3;
        form.add(travelersField, gbc);

        // ---------- BUDGET ----------
        gbc.gridx = 2; gbc.gridy = 2;
        form.add(fieldLabel("\uD83D\uDCB0  Total Budget (Rs.)"), gbc);

        budgetField = new JTextField();
        styleField(budgetField);
        gbc.gridy = 3;
        form.add(budgetField, gbc);

        // ---------- SUGGESTION ----------
        RoundedPanel suggestionBox = new RoundedPanel(new Color(232, 241, 255), null, 18, false);
        suggestionBox.setLayout(new BorderLayout());
        suggestionBox.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));

        JLabel suggestion = label("\uD83D\uDCA1  Select a destination and category",
            ef(Font.BOLD, 14), new Color(40, 100, 180));
        suggestionBox.add(suggestion, BorderLayout.CENTER);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 3;
        gbc.insets = new Insets(18, 8, 6, 8);
        form.add(suggestionBox, gbc);

        // ---------- CREATE BUTTON ----------
        GradButton createButton = new GradButton("\uD83D\uDE80   Create Smart Trip",
            new Color(40, 100, 235), new Color(150, 70, 225), 17);
        gbc.gridy = 5;
        gbc.insets = new Insets(14, 8, 6, 8);
        form.add(createButton, gbc);

        gbc.gridy = 6;
        gbc.insets = new Insets(0, 8, 0, 8);
        form.add(Box.createHorizontalStrut(780), gbc);

        createButton.addActionListener(e -> createTrip());

        destinationBox.addActionListener(e -> updateSuggestion(suggestion));
        categoryBox.addActionListener(e -> updateSuggestion(suggestion));

        WidthPanel center = new WidthPanel();
        center.setLayout(new GridBagLayout());
        center.setBorder(BorderFactory.createEmptyBorder(18, 28, 24, 28));
        GridBagConstraints c = new GridBagConstraints();
        c.anchor = GridBagConstraints.NORTH;
        c.weighty = 1;
        center.add(form, c);

        contentPanel.add(makeScroll(center), BorderLayout.CENTER);
        refresh();
    }

    // =====================================================
    // LOAD ALL DESTINATIONS
    // =====================================================

    private void loadDestinations()
    {
        destinationBox.removeAllItems();

        ArrayList<Destination> places = engine.getAllPlaces();

        for(Destination d : places)
        {
            destinationBox.addItem(d.getName());
        }
    }

    // =====================================================
    // SUGGESTION
    // =====================================================

    private void updateSuggestion(JLabel label)
    {
        Object selected = destinationBox.getEditor().getItem();

        if(selected == null)
        {
            return;
        }

        String name = selected.toString();

        Destination d = engine.searchDestination(name);

        if(d != null)
        {
            label.setText("<html><body style='width:620px'>\uD83D\uDCA1  Suggested: "
                + esc(d.getDescription()) + "</body></html>");
        }
        else
        {
            label.setText("\uD83D\uDCA1  Type any Indian destination, e.g. Pandharpur");
        }
    }

    // =====================================================
    // CREATE TRIP
    // =====================================================

    private void createTrip()
    {
        try
        {
            String destination = destinationBox.getEditor().getItem().toString().trim();

            int days = Integer.parseInt(daysField.getText().trim());
            int travelers = Integer.parseInt(travelersField.getText().trim());
            double budget = Double.parseDouble(budgetField.getText().trim());

            String category = categoryBox.getSelectedItem().toString();

            if(destination.equals(""))
            {
                showMessage("\u26A0\uFE0F", "Missing destination", "Please enter destination.");
                return;
            }

            if(days <= 0)
            {
                showMessage("\u26A0\uFE0F", "Invalid days", "Days must be greater than 0.");
                return;
            }

            if(travelers <= 0)
            {
                showMessage("\u26A0\uFE0F", "Invalid travellers", "Travellers must be greater than 0.");
                return;
            }

            if(budget <= 0)
            {
                showMessage("\u26A0\uFE0F", "Invalid budget", "Budget must be greater than 0.");
                return;
            }

            Destination d = engine.searchDestination(destination);

            if(d != null)
            {
                destination = d.getName();
            }

            trip = new Trip(destination, days, travelers, budget, category);

            showMessage(
                "\u2705",
                "Trip created successfully!",
                "\uD83D\uDCCD Destination: " + destination
                + "\n\uD83D\uDCC6 Days: " + days
                + "\n\uD83D\uDC65 Travellers: " + travelers
                + "\n\uD83D\uDCB0 Budget: " + money(budget)
                + "\n\uD83C\uDFF7\uFE0F Category: " + category
            );

            showItinerary();
        }
        catch(Exception ex)
        {
            showMessage("\u26A0\uFE0F", "Invalid input", "Please enter valid numbers.");
        }
    }

    // =====================================================
    // RECOMMENDATIONS
    // =====================================================

    private void showRecommendations()
    {
        clearContent();
        setActive(2);

        contentPanel.add(
            createHeader("\uD83D\uDDFA\uFE0F", "Smart Recommendations",
                "Discover the best places for the kind of trip you love",
                new Color(0, 160, 115), new Color(40, 120, 220)),
            BorderLayout.NORTH
        );

        JPanel main = new JPanel(new BorderLayout(0, 14));
        main.setBackground(BG_COLOR);
        main.setBorder(BorderFactory.createEmptyBorder(18, 28, 0, 28));

        // ---------- FILTER CARD ----------
        RoundedPanel filter = new RoundedPanel(Color.WHITE, null, 24, true);
        filter.setLayout(new BorderLayout(0, 12));
        filter.setBorder(BorderFactory.createEmptyBorder(16, 22, 24, 22));

        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        row.setOpaque(false);

        JComboBox<String> category = new JComboBox<>(CATEGORIES);
        styleCombo(category, true);
        category.setPreferredSize(new Dimension(230, 44));

        GradButton search = new GradButton("\u2728  Show Suggestions",
            new Color(0, 160, 115), new Color(40, 130, 215), 15);

        row.add(label("\uD83D\uDD0E  Choose Category:", ef(Font.BOLD, 15), TEXT_DARK));
        row.add(category);
        row.add(search);

        JPanel chips = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        chips.setOpaque(false);
        chips.add(label("Popular:", tf(Font.PLAIN, 13), TEXT_MUTED));

        String[] popular = { "Beaches", "Temple", "Mountains", "Historical", "Wildlife", "Forts", "Food" };

        JPanel results = verticalBox();

        for(int i = 0; i < popular.length; i++)
        {
            final String p = popular[i];
            Color accent = PALETTE[i % PALETTE.length][0];
            GradButton cb = new GradButton(catEmoji(p) + " " + p, accent, accent.brighter(), 12);
            cb.setBorder(BorderFactory.createEmptyBorder(5, 14, 5, 14));
            cb.addActionListener(e ->
            {
                category.setSelectedItem(p);
                populateRecommendations(results, p);
            });
            chips.add(cb);
        }

        filter.add(row, BorderLayout.NORTH);
        filter.add(chips, BorderLayout.CENTER);

        search.addActionListener(e ->
            populateRecommendations(results, category.getSelectedItem().toString()));

        // ---------- RESULTS ----------
        results.add(createEmptyStateCard(
            "\uD83E\uDDED", "Pick a category to begin",
            "Choose a travel category above and tap Show Suggestions to see matching destinations."));

        main.add(filter, BorderLayout.NORTH);

        WidthPanel resultHolder = new WidthPanel();
        resultHolder.setLayout(new BorderLayout());
        resultHolder.setBorder(BorderFactory.createEmptyBorder(4, 0, 22, 0));
        resultHolder.add(results, BorderLayout.NORTH);

        main.add(makeScroll(resultHolder), BorderLayout.CENTER);

        contentPanel.add(main, BorderLayout.CENTER);
        refresh();
    }

    private JPanel createEmptyStateCard(String emoji, String title, String text)
    {
        RoundedPanel card = new RoundedPanel(Color.WHITE, null, 24, true);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(34, 20, 42, 20));

        JLabel icon = label(emoji, ef(Font.PLAIN, 54), new Color(0, 160, 115));
        icon.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel t = label(title, tf(Font.BOLD, 20), TEXT_DARK);
        t.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel d = label(text, tf(Font.PLAIN, 14), TEXT_MUTED);
        d.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(icon);
        card.add(Box.createVerticalStrut(10));
        card.add(t);
        card.add(Box.createVerticalStrut(6));
        card.add(d);
        return card;
    }

    private void populateRecommendations(JPanel results, String selected)
    {
        results.removeAll();

        ArrayList<Destination> list = engine.getRecommendations(selected);

        JPanel head = new JPanel(new BorderLayout());
        head.setOpaque(false);
        head.setBorder(BorderFactory.createEmptyBorder(2, 4, 12, 4));
        head.setAlignmentX(Component.CENTER_ALIGNMENT);
        head.add(label(catEmoji(selected) + "  " + selected + " destinations",
            ef(Font.BOLD, 20), TEXT_DARK), BorderLayout.WEST);
        head.add(label(list.size() + " found", tf(Font.PLAIN, 14), TEXT_MUTED), BorderLayout.EAST);
        results.add(head);

        if(list.size() == 0)
        {
            results.add(createEmptyStateCard("\uD83D\uDE15", "No destinations found",
                "Try another category."));
        }

        int count = 1;
        for(Destination d : list)
        {
            JPanel card = createPlaceCard(count, d);
            card.setAlignmentX(Component.CENTER_ALIGNMENT);
            results.add(card);
            results.add(Box.createVerticalStrut(12));
            count++;
        }

        results.revalidate();
        results.repaint();
    }

    private JPanel createPlaceCard(int number, Destination d)
    {
        Color accent = PALETTE[(number - 1) % PALETTE.length][0];
        Color soft = PALETTE[(number - 1) % PALETTE.length][1];

        RoundedPanel card = new RoundedPanel(Color.WHITE, null, 22, true);
        card.setLayout(new BorderLayout(18, 0));
        card.setBorder(BorderFactory.createEmptyBorder(16, 20, 22, 22));

        CirclePanel circle = new CirclePanel(soft);
        circle.setPreferredSize(new Dimension(60, 60));
        circle.setLayout(new GridBagLayout());
        circle.add(label(catEmoji(d.getType()), ef(Font.PLAIN, 26), accent));

        JPanel iconWrap = new JPanel(new BorderLayout());
        iconWrap.setOpaque(false);
        iconWrap.add(circle, BorderLayout.NORTH);

        JPanel center = verticalBox();

        JLabel name = label(number + ".  " + d.getName(), tf(Font.BOLD, 19), TEXT_DARK);
        name.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel chipRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        chipRow.setOpaque(false);
        chipRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        chipRow.add(chip(catEmoji(d.getType()) + " " + d.getType(), soft, accent));
        if(d.getState() != null && !d.getState().isEmpty())
        {
            chipRow.add(chip("\uD83D\uDCCD " + d.getState(), new Color(237, 240, 248), TEXT_MUTED));
        }

        JLabel desc = label("<html><body style='width:520px'>" + esc(d.getDescription()) + "</body></html>",
            tf(Font.PLAIN, 14), TEXT_MUTED);
        desc.setAlignmentX(Component.LEFT_ALIGNMENT);

        center.add(name);
        center.add(Box.createVerticalStrut(6));
        center.add(chipRow);
        center.add(Box.createVerticalStrut(8));
        center.add(desc);

        JPanel price = verticalBox();
        JLabel amount = label(money(d.getCostPerDay()), tf(Font.BOLD, 20), accent);
        amount.setAlignmentX(Component.RIGHT_ALIGNMENT);
        JLabel per = label("per day (est.)", tf(Font.PLAIN, 12), TEXT_MUTED);
        per.setAlignmentX(Component.RIGHT_ALIGNMENT);
        price.add(amount);
        price.add(per);

        JPanel priceWrap = new JPanel(new BorderLayout());
        priceWrap.setOpaque(false);
        priceWrap.add(price, BorderLayout.NORTH);

        card.add(iconWrap, BorderLayout.WEST);
        card.add(center, BorderLayout.CENTER);
        card.add(priceWrap, BorderLayout.EAST);
        return card;
    }

    // =====================================================
    // BUDGET
    // =====================================================

    private void showBudget()
    {
        clearContent();
        setActive(3);

        contentPanel.add(
            createHeader("\uD83D\uDCB0", "Smart Budget",
                trip == null ? "Estimated cost breakdown for your trip"
                    : "\uD83D\uDCCD " + trip.getDestination() + "   \u2022   "
                        + trip.getDays() + " days   \u2022   " + trip.getTravelers() + " travellers",
                new Color(245, 140, 20), new Color(235, 75, 110)),
            BorderLayout.NORTH
        );

        if(trip == null)
        {
            contentPanel.add(
                createEmptyState("\uD83E\uDDFE", "No trip created yet",
                    "Go to Plan My Trip and create a trip first.",
                    "\uD83E\uDDF3   Plan My Trip", () -> showPlanTrip(),
                    new Color(245, 140, 20), new Color(235, 75, 110)),
                BorderLayout.CENTER
            );
            refresh();
            return;
        }

        BudgetCalculator calc = new BudgetCalculator();

        double acc = calc.calculateAccommodationCost(trip);
        double food = calc.calculateFoodCost(trip);
        double travel = calc.calculateTravelCost(trip);
        double act = calc.calculateActivityCost(trip);
        double total = acc + food + travel + act;
        double budget = trip.getBudget();
        double diff = budget - total;
        boolean within = diff >= 0;

        JPanel box = verticalBox();

        // ---------- COST CARDS ----------
        JPanel costs = new JPanel(new GridLayout(1, 4, 16, 0));
        costs.setOpaque(false);
        costs.setAlignmentX(Component.CENTER_ALIGNMENT);
        costs.add(createCostCard("\uD83C\uDFE8", "Stay", trip.getAccommodationType(), acc, total, 0));
        costs.add(createCostCard("\uD83C\uDF7D\uFE0F", "Food", trip.getFoodPreference(), food, total, 1));
        costs.add(createCostCard("\uD83D\uDE86", "Travel", trip.getBudgetType(), travel, total, 2));
        costs.add(createCostCard("\uD83C\uDFAF", "Activities", trip.getActivityPreference(), act, total, 3));
        box.add(costs);
        box.add(Box.createVerticalStrut(18));

        // ---------- TOTAL BANNER ----------
        Color b1 = within ? new Color(0, 165, 120) : new Color(230, 75, 85);
        Color b2 = within ? new Color(40, 120, 225) : new Color(250, 140, 60);

        RoundedPanel banner = new RoundedPanel(b1, b2, 26, true);
        banner.setLayout(new BorderLayout(0, 14));
        banner.setBorder(BorderFactory.createEmptyBorder(20, 28, 30, 28));
        banner.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel numbers = new JPanel(new GridLayout(1, 3, 20, 0));
        numbers.setOpaque(false);
        numbers.add(bannerStat("ESTIMATED TOTAL", money(total)));
        numbers.add(bannerStat("YOUR BUDGET", money(budget)));
        numbers.add(bannerStat(within ? "YOU SAVE" : "OVER BUDGET BY", money(Math.abs(diff))));

        JPanel status = new JPanel(new BorderLayout(0, 8));
        status.setOpaque(false);
        double ratio = budget > 0 ? total / budget : 1;
        status.add(new BudgetBar(ratio, within ? new Color(255, 255, 255) : new Color(255, 235, 150)),
            BorderLayout.CENTER);
        status.add(label(within
                ? "\u2705  WITHIN YOUR PLANNED BUDGET  (" + Math.round(ratio * 100) + "% used)"
                : "\u26A0\uFE0F  ABOVE YOUR PLANNED BUDGET  (" + Math.round(ratio * 100) + "% of budget)",
            ef(Font.BOLD, 14), Color.WHITE), BorderLayout.SOUTH);

        banner.add(numbers, BorderLayout.NORTH);
        banner.add(status, BorderLayout.CENTER);
        box.add(banner);
        box.add(Box.createVerticalStrut(18));

        // ---------- TRIP DETAILS ----------
        RoundedPanel details = new RoundedPanel(Color.WHITE, null, 24, true);
        details.setLayout(new BorderLayout(0, 12));
        details.setBorder(BorderFactory.createEmptyBorder(16, 22, 24, 22));
        details.setAlignmentX(Component.CENTER_ALIGNMENT);
        details.add(label("\uD83E\uDDF3  Trip Details", ef(Font.BOLD, 16), TEXT_DARK), BorderLayout.NORTH);

        ArrayList<JPanel> chipList = new ArrayList<>();
        chipList.add(chip("\uD83D\uDCCD " + trip.getDestination(), PALETTE[0][1], PALETTE[0][0]));
        chipList.add(chip("\uD83D\uDCC6 " + trip.getDays() + " days", PALETTE[1][1], PALETTE[1][0]));
        chipList.add(chip("\uD83D\uDC65 " + trip.getTravelers() + " travellers", PALETTE[2][1], PALETTE[2][0]));
        chipList.add(chip("\uD83C\uDF92 " + trip.getTravelType(), PALETTE[3][1], PALETTE[3][0]));
        chipList.add(chip("\uD83D\uDCB3 " + trip.getBudgetType(), PALETTE[4][1], PALETTE[4][0]));
        chipList.add(chip("\uD83C\uDFE8 " + trip.getAccommodationType(), PALETTE[5][1], PALETTE[5][0]));
        chipList.add(chip("\uD83C\uDF7D\uFE0F " + trip.getFoodPreference(), PALETTE[0][1], PALETTE[0][0]));
        chipList.add(chip("\uD83C\uDFAF " + trip.getActivityPreference(), PALETTE[1][1], PALETTE[1][0]));
        details.add(chipRows(chipList, 4), BorderLayout.CENTER);
        box.add(details);
        box.add(Box.createVerticalStrut(12));

        JLabel note = label("\u2139\uFE0F  This is an estimated offline calculation.", ef(Font.PLAIN, 13), TEXT_MUTED);
        note.setAlignmentX(Component.CENTER_ALIGNMENT);
        JPanel noteRow = new JPanel(new FlowLayout(FlowLayout.CENTER));
        noteRow.setOpaque(false);
        noteRow.setAlignmentX(Component.CENTER_ALIGNMENT);
        noteRow.add(note);
        box.add(noteRow);

        contentPanel.add(makeScroll(holder(box)), BorderLayout.CENTER);
        refresh();
    }

    private JPanel bannerStat(String caption, String value)
    {
        JPanel p = new JPanel(new GridLayout(2, 1, 0, 2));
        p.setOpaque(false);
        p.add(label(caption, tf(Font.BOLD, 12), new Color(225, 235, 255)));
        p.add(label(value, tf(Font.BOLD, 26), Color.WHITE));
        return p;
    }

    private JPanel createCostCard(String emoji, String title, String sub, double amount, double total, int palette)
    {
        Color accent = PALETTE[palette][0];
        Color soft = PALETTE[palette][1];

        RoundedPanel card = new RoundedPanel(Color.WHITE, null, 24, true);
        card.setLayout(new BorderLayout(0, 8));
        card.setBorder(BorderFactory.createEmptyBorder(18, 20, 26, 20));

        CirclePanel circle = new CirclePanel(soft);
        circle.setPreferredSize(new Dimension(52, 52));
        circle.setLayout(new GridBagLayout());
        circle.add(label(emoji, ef(Font.PLAIN, 24), accent));

        JPanel top = new JPanel(new BorderLayout(12, 0));
        top.setOpaque(false);
        JPanel circleWrap = new JPanel(new BorderLayout());
        circleWrap.setOpaque(false);
        circleWrap.add(circle, BorderLayout.NORTH);
        JPanel names = new JPanel(new GridLayout(2, 1));
        names.setOpaque(false);
        names.add(label(title, tf(Font.BOLD, 15), TEXT_DARK));
        names.add(label(sub == null ? "" : sub, tf(Font.PLAIN, 12), TEXT_MUTED));
        top.add(circleWrap, BorderLayout.WEST);
        top.add(names, BorderLayout.CENTER);

        int pct = total > 0 ? (int) Math.round(amount * 100.0 / total) : 0;

        JPanel bottom = new JPanel(new GridLayout(2, 1, 0, 2));
        bottom.setOpaque(false);
        bottom.add(label(money(amount), tf(Font.BOLD, 21), accent));
        bottom.add(label(pct + "% of total", tf(Font.PLAIN, 12), TEXT_MUTED));

        card.add(top, BorderLayout.NORTH);
        card.add(bottom, BorderLayout.CENTER);
        return card;
    }

    // =====================================================
    // ITINERARY
    // =====================================================

    private void showItinerary()
    {
        clearContent();
        setActive(4);

        contentPanel.add(
            createHeader("\uD83D\uDCC5", "Smart Itinerary",
                trip == null ? "Your day-by-day travel plan"
                    : "\uD83D\uDCCD " + trip.getDestination() + "   \u2022   "
                        + trip.getDays() + " days   \u2022   " + trip.getTravelers() + " travellers",
                new Color(120, 70, 220), new Color(225, 70, 140)),
            BorderLayout.NORTH
        );

        if(trip == null)
        {
            contentPanel.add(
                createEmptyState("\uD83D\uDDD3\uFE0F", "No trip created yet",
                    "Go to Plan My Trip and create your trip.",
                    "\uD83E\uDDF3   Plan My Trip", () -> showPlanTrip(),
                    new Color(120, 70, 220), new Color(225, 70, 140)),
                BorderLayout.CENTER
            );
            refresh();
            return;
        }

        Destination d = engine.searchDestination(trip.getDestination());

        ArrayList<Destination> list = new ArrayList<>();

        if(d != null)
        {
            list.add(d);
        }

        ItineraryGenerator generator = new ItineraryGenerator();

        String text = generator.generate(trip, list);

        // ---------- PARSE TEXT ----------
        ArrayList<String[]> header = new ArrayList<>();
        ArrayList<String> dayTitles = new ArrayList<>();
        ArrayList<ArrayList<String[]>> dayItems = new ArrayList<>();
        ArrayList<String> extra = new ArrayList<>();
        ArrayList<String[]> current = null;

        for(String raw : text.split("\\r?\\n"))
        {
            String line = raw.trim();

            if(line.isEmpty() || line.startsWith("===") || line.startsWith("---"))
            {
                continue;
            }

            if(line.equalsIgnoreCase("SMART ITINERARY"))
            {
                continue;
            }

            if(line.toUpperCase().startsWith("DAY "))
            {
                dayTitles.add(line);
                current = new ArrayList<>();
                dayItems.add(current);
                continue;
            }

            int idx = line.indexOf(':');

            if(idx > 0 && idx < 24)
            {
                String k = line.substring(0, idx).trim();
                String v = line.substring(idx + 1).trim();

                if(current == null)
                {
                    header.add(new String[] { k, v });
                }
                else
                {
                    current.add(new String[] { k, v });
                }
            }
            else
            {
                extra.add(line);
            }
        }

        JPanel box = verticalBox();

        // ---------- SUMMARY CHIPS ----------
        RoundedPanel summary = new RoundedPanel(Color.WHITE, null, 24, true);
        summary.setLayout(new BorderLayout(0, 10));
        summary.setBorder(BorderFactory.createEmptyBorder(16, 22, 24, 22));
        summary.setAlignmentX(Component.CENTER_ALIGNMENT);
        summary.add(label("\uD83E\uDDED  Trip Summary", ef(Font.BOLD, 16), TEXT_DARK), BorderLayout.NORTH);

        ArrayList<JPanel> summaryChips = new ArrayList<>();

        int ci = 0;
        for(String[] kv : header)
        {
            summaryChips.add(chip(headerEmoji(kv[0]) + " " + kv[0] + ": " + kv[1],
                PALETTE[ci % PALETTE.length][1], PALETTE[ci % PALETTE.length][0]));
            ci++;
        }

        summary.add(chipRows(summaryChips, 4), BorderLayout.CENTER);
        box.add(summary);
        box.add(Box.createVerticalStrut(16));

        // ---------- DAY CARDS ----------
        for(int i = 0; i < dayTitles.size(); i++)
        {
            JPanel card = createDayCard(i, dayTitles.get(i), dayItems.get(i));
            card.setAlignmentX(Component.CENTER_ALIGNMENT);
            box.add(card);
            box.add(Box.createVerticalStrut(14));
        }

        // ---------- EXTRA TEXT ----------
        if(!extra.isEmpty())
        {
            StringBuilder sb = new StringBuilder();
            for(String s : extra)
            {
                sb.append(s).append("\n");
            }

            RoundedPanel notes = new RoundedPanel(new Color(255, 248, 225), null, 20, false);
            notes.setLayout(new BorderLayout());
            notes.setBorder(BorderFactory.createEmptyBorder(14, 20, 14, 20));
            notes.setAlignmentX(Component.CENTER_ALIGNMENT);
            notes.add(label("<html><body style='width:700px'>\uD83D\uDCDD  " + toHtml(sb.toString().trim()) + "</body></html>",
                ef(Font.PLAIN, 14), new Color(120, 85, 10)), BorderLayout.CENTER);
            box.add(notes);
            box.add(Box.createVerticalStrut(10));
        }

        JPanel endRow = new JPanel(new FlowLayout(FlowLayout.CENTER));
        endRow.setOpaque(false);
        endRow.setAlignmentX(Component.CENTER_ALIGNMENT);
        endRow.add(label("\uD83C\uDF89  Have a wonderful trip!", ef(Font.BOLD, 15), new Color(120, 70, 220)));
        box.add(endRow);

        contentPanel.add(makeScroll(holder(box)), BorderLayout.CENTER);
        refresh();
    }

    private String headerEmoji(String key)
    {
        String k = key.toLowerCase();
        if(k.startsWith("destination")) return "\uD83D\uDCCD";
        if(k.startsWith("state")) return "\uD83D\uDDFA\uFE0F";
        if(k.startsWith("days")) return "\uD83D\uDCC6";
        if(k.startsWith("travellers") || k.startsWith("travelers")) return "\uD83D\uDC65";
        if(k.startsWith("travel type")) return "\uD83C\uDF92";
        if(k.startsWith("suggestion")) return "\uD83D\uDCA1";
        if(k.startsWith("accommodation")) return "\uD83C\uDFE8";
        if(k.startsWith("food")) return "\uD83C\uDF7D\uFE0F";
        if(k.startsWith("activity")) return "\uD83C\uDFAF";
        return "\uD83D\uDCCC";
    }

    private JPanel createDayCard(int index, String title, ArrayList<String[]> items)
    {
        Color accent = PALETTE[index % PALETTE.length][0];
        Color soft = PALETTE[index % PALETTE.length][1];

        RoundedPanel card = new RoundedPanel(Color.WHITE, null, 24, true);
        card.setLayout(new BorderLayout(20, 0));
        card.setBorder(BorderFactory.createEmptyBorder(18, 22, 26, 22));

        // ----- badge -----
        String dayText = title.toUpperCase().replace("DAY", "").trim();

        CirclePanel badge = new CirclePanel(accent);
        badge.setPreferredSize(new Dimension(70, 70));
        badge.setLayout(new GridLayout(2, 1));
        JLabel d1 = label("DAY", tf(Font.BOLD, 12), Color.WHITE);
        d1.setHorizontalAlignment(SwingConstants.CENTER);
        d1.setVerticalAlignment(SwingConstants.BOTTOM);
        JLabel d2 = label(dayText, tf(Font.BOLD, 24), Color.WHITE);
        d2.setHorizontalAlignment(SwingConstants.CENTER);
        d2.setVerticalAlignment(SwingConstants.TOP);
        badge.add(d1);
        badge.add(d2);

        JPanel badgeWrap = new JPanel(new BorderLayout());
        badgeWrap.setOpaque(false);
        badgeWrap.add(badge, BorderLayout.NORTH);

        // ----- rows -----
        JPanel rows = new JPanel(new GridLayout(Math.max(1, items.size()), 1, 0, 10));
        rows.setOpaque(false);

        for(String[] kv : items)
        {
            String k = kv[0].toLowerCase();
            String emoji = "\uD83D\uDCCC";
            Color rc = accent;
            Color rs = soft;

            if(k.startsWith("morning"))
            {
                emoji = "\uD83C\uDF05";
                rc = PALETTE[2][0];
                rs = PALETTE[2][1];
            }
            else if(k.startsWith("afternoon"))
            {
                emoji = "\u2600\uFE0F";
                rc = PALETTE[0][0];
                rs = PALETTE[0][1];
            }
            else if(k.startsWith("evening") || k.startsWith("night"))
            {
                emoji = "\uD83C\uDF19";
                rc = PALETTE[3][0];
                rs = PALETTE[3][1];
            }

            JPanel row = new JPanel(new BorderLayout(16, 0));
            row.setOpaque(false);

            JPanel chipWrap = new JPanel(new BorderLayout());
            chipWrap.setOpaque(false);
            chipWrap.setPreferredSize(new Dimension(140, 30));
            chipWrap.add(chip(emoji + "  " + kv[0], rs, rc), BorderLayout.NORTH);

            row.add(chipWrap, BorderLayout.WEST);
            row.add(label("<html><body style='width:560px'>" + esc(kv[1]) + "</body></html>", tf(Font.PLAIN, 15), TEXT_DARK), BorderLayout.CENTER);
            rows.add(row);
        }

        card.add(badgeWrap, BorderLayout.WEST);
        card.add(rows, BorderLayout.CENTER);
        return card;
    }

    // =====================================================
    // AI ASSISTANT
    // =====================================================

    private void showAIAssistant()
    {
        clearContent();
        setActive(5);

        contentPanel.add(
            createHeader("\uD83E\uDD16", "AI Travel Assistant",
                "Ask me anything about destinations, food, culture and safety",
                new Color(130, 70, 225), new Color(60, 120, 240)),
            BorderLayout.NORTH
        );

        JPanel main = new JPanel(new BorderLayout(0, 12));
        main.setBackground(BG_COLOR);
        main.setBorder(BorderFactory.createEmptyBorder(18, 28, 22, 28));

        // ---------- CHAT AREA ----------
        RoundedPanel chatCard = new RoundedPanel(new Color(236, 241, 255), null, 26, true);
        chatCard.setLayout(new BorderLayout());
        chatCard.setBorder(BorderFactory.createEmptyBorder(8, 8, 14, 8));

        chatPanel = verticalBox();
        chatPanel.setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));

        WidthPanel view = new WidthPanel();
        view.setLayout(new BorderLayout());
        view.add(chatPanel, BorderLayout.NORTH);

        chatScroll = makeScroll(view);
        chatCard.add(chatScroll, BorderLayout.CENTER);

        addBubble(
            "\uD83D\uDC4B Hello! I am your offline travel assistant.\n\n"
            + "Ask me things like:\n"
            + "\u2022 Tell me about Pandharpur\n"
            + "\u2022 History of Pandharpur\n"
            + "\u2022 Story of Pandharpur\n"
            + "\u2022 Food in Goa\n"
            + "\u2022 Culture of Jaipur\n"
            + "\u2022 Places near Hampi\n"
            + "\u2022 Festivals in Varanasi\n"
            + "\u2022 Architecture of Hampi\n"
            + "\u2022 Is solo travel safe?\n"
            + "\u2022 What should I do before travelling?\n"
            + "\u2022 Create my itinerary\n"
            + "\u2022 Give me my budget\n"
            + "\u2022 Compare Goa and Manali",
            false
        );

        // ---------- QUICK QUESTIONS ----------
        JPanel quick = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        quick.setOpaque(false);

        String[][] qs =
        {
            { "\uD83C\uDF74", "Food in Goa" },
            { "\uD83D\uDCDC", "History of Hampi" },
            { "\uD83D\uDEE1\uFE0F", "Is solo travel safe?" },
            { "\uD83D\uDCC5", "Create my itinerary" },
            { "\uD83D\uDCB0", "Give me my budget" }
        };

        chatInput = new JTextField();

        for(int i = 0; i < qs.length; i++)
        {
            final String q = qs[i][1];
            Color accent = PALETTE[i % PALETTE.length][0];
            GradButton qb = new GradButton(qs[i][0] + " " + q, accent, accent.brighter(), 12);
            qb.setBorder(BorderFactory.createEmptyBorder(6, 14, 6, 14));
            qb.addActionListener(e ->
            {
                chatInput.setText(q);
                sendMessage();
            });
            quick.add(qb);
        }

        // ---------- INPUT BAR ----------
        RoundedPanel inputBar = new RoundedPanel(Color.WHITE, null, 26, true);
        inputBar.setLayout(new BorderLayout(10, 0));
        inputBar.setBorder(BorderFactory.createEmptyBorder(10, 14, 16, 12));

        chatInput.setFont(ef(Font.PLAIN, 16));
        chatInput.setForeground(TEXT_DARK);
        chatInput.setBorder(BorderFactory.createCompoundBorder(
            new RoundBorder(new Color(200, 212, 240), 18),
            BorderFactory.createEmptyBorder(8, 12, 8, 12)
        ));

        GradButton sendButton = new GradButton("Send  \u27A4", new Color(52, 120, 246), new Color(140, 80, 230), 16);

        inputBar.add(label("\uD83D\uDCAC", ef(Font.PLAIN, 22), new Color(52, 120, 246)), BorderLayout.WEST);
        inputBar.add(chatInput, BorderLayout.CENTER);
        inputBar.add(sendButton, BorderLayout.EAST);

        sendButton.addActionListener(e -> sendMessage());
        chatInput.addActionListener(e -> sendMessage());

        JPanel south = new JPanel(new BorderLayout(0, 10));
        south.setOpaque(false);
        south.add(quick, BorderLayout.NORTH);
        south.add(inputBar, BorderLayout.CENTER);

        main.add(chatCard, BorderLayout.CENTER);
        main.add(south, BorderLayout.SOUTH);

        contentPanel.add(main, BorderLayout.CENTER);
        refresh();

        SwingUtilities.invokeLater(() -> chatInput.requestFocusInWindow());
    }

    // =====================================================
    // CHAT BUBBLES
    // =====================================================

    private JPanel addBubble(String text, boolean user)
    {
        JPanel row = new JPanel(new BorderLayout());
        row.setOpaque(false);
        row.setBorder(BorderFactory.createEmptyBorder(6, 0, 6, 0));

        Font f = ef(Font.PLAIN, 15);
        FontMetrics fm = chatPanel.getFontMetrics(f);
        int widest = 40;
        for(String line : text.split("\\r?\\n"))
        {
            widest = Math.max(widest, fm.stringWidth(line));
        }
        int w = Math.min(520, widest + 14);

        RoundedPanel bubble;
        Color fg;

        if(user)
        {
            bubble = new RoundedPanel(new Color(52, 120, 246), new Color(130, 85, 235), 22, false);
            bubble.setBorder(BorderFactory.createEmptyBorder(12, 18, 12, 18));
            fg = Color.WHITE;
        }
        else
        {
            bubble = new RoundedPanel(Color.WHITE, null, 22, true);
            bubble.setBorder(BorderFactory.createEmptyBorder(12, 18, 18, 18));
            fg = TEXT_DARK;
        }

        bubble.setLayout(new BorderLayout());

        JLabel msg = new JLabel("<html><body style='width:" + w + "px'>" + toHtml(text) + "</body></html>");
        msg.setFont(f);
        msg.setForeground(fg);
        bubble.add(msg, BorderLayout.CENTER);

        CirclePanel avatar = new CirclePanel(user ? new Color(255, 214, 120) : new Color(214, 200, 255));
        avatar.setPreferredSize(new Dimension(42, 42));
        avatar.setLayout(new GridBagLayout());
        avatar.add(label(user ? "\uD83D\uDE0E" : "\uD83E\uDD16", ef(Font.PLAIN, 20), new Color(90, 60, 160)));

        JPanel avatarWrap = new JPanel(new BorderLayout());
        avatarWrap.setOpaque(false);
        avatarWrap.add(avatar, BorderLayout.NORTH);

        JPanel bubbleWrap = new JPanel(new BorderLayout());
        bubbleWrap.setOpaque(false);
        bubbleWrap.add(bubble, BorderLayout.NORTH);

        JPanel line = new JPanel(new BorderLayout(10, 0));
        line.setOpaque(false);

        if(user)
        {
            line.add(bubbleWrap, BorderLayout.CENTER);
            line.add(avatarWrap, BorderLayout.EAST);
            row.add(line, BorderLayout.EAST);
        }
        else
        {
            line.add(avatarWrap, BorderLayout.WEST);
            line.add(bubbleWrap, BorderLayout.CENTER);
            row.add(line, BorderLayout.WEST);
        }

        chatPanel.add(row);
        chatPanel.revalidate();
        chatPanel.repaint();
        scrollChatToBottom();
        return row;
    }

    private void scrollChatToBottom()
    {
        SwingUtilities.invokeLater(() ->
        {
            if(chatScroll == null) return;
            JScrollBar bar = chatScroll.getVerticalScrollBar();
            bar.setValue(bar.getMaximum());
        });
    }

    // =====================================================
    // SEND MESSAGE
    // =====================================================

    private void sendMessage()
    {
        String question = chatInput.getText().trim();

        if(question.equals(""))
        {
            return;
        }

        addBubble(question, true);
        chatInput.setText("");

        String answer = aiAssistant.getResponse(question, trip);

        final JPanel panelAtSend = chatPanel;
        final JPanel typing = addBubble("\uD83D\uDCAD  typing...", false);

        Timer timer = new Timer(450, e ->
        {
            panelAtSend.remove(typing);
            if(panelAtSend == chatPanel)
            {
                addBubble(answer, false);
            }
            panelAtSend.revalidate();
            panelAtSend.repaint();
            scrollChatToBottom();
        });
        timer.setRepeats(false);
        timer.start();
    }

    // =====================================================
    // MAIN
    // =====================================================

    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(() ->
        {
            new Dashboard();
        });
    }
}
