
package applet;

import java.applet.Applet;
import java.awt.*;
import java.awt.event.*;
import javax.swing.JComboBox;

import model.Activity;
import model.ActivityReport;
import model.Reportable;
import service.ActivityService;

public class FitnessApplet extends Applet implements ActionListener {

    private ActivityService service = new ActivityService();

    private CardLayout cardLayout = new CardLayout();
    private Panel pages = new Panel(cardLayout);

    // THEME COLOURS
    private final Color NAVY = new Color(20, 31, 54);
    private final Color NAVY2 = new Color(37, 53, 80);
    private final Color BLUE = new Color(43, 76, 225);
    private final Color LIGHT_BLUE = new Color(226, 233, 255);
    private final Color TEAL = new Color(0, 150, 136);
    private final Color ORANGE = new Color(230, 145, 48);
    private final Color BG = new Color(241, 244, 250);
    private final Color WHITE = Color.WHITE;
    private final Color DARK = new Color(38, 49, 68);
    private final Color GREY = new Color(125, 135, 150);
    private final Color BORDER = new Color(225, 230, 239);

    private Label status;
    private Label countValue, distanceValue, durationValue;

    private JComboBox<String> addType, updateType;
    private Label addDistanceLabel, updateDistanceLabel;

    private TextField addDate, addDistance, addDuration;
    private TextField searchId, updateId, updateDate;
    private TextField updateDistance, updateDuration, deleteId;
    private TextField paceId;
    private Label paceResult;

    private TextArea searchResult, displayResult;

    private NavButton[] navButtons = new NavButton[7];

    private String[] navNames = {
        "Dashboard",
        "Add Activity",
        "Search Activity",
        "Update Activity",
        "Display Activities",
        "Delete Activity",
        "Calculate Pace"
    };

    // ---------------- INITIALIZATION ----------------

    public void init() {
        setLayout(new BorderLayout());
        setBackground(BG);

        add(createSidebar(), BorderLayout.WEST);

        Panel right = new Panel(new BorderLayout());
        right.setBackground(BG);

        right.add(createHeader(), BorderLayout.NORTH);

        pages.setBackground(BG);

        pages.add(createDashboard(), "Dashboard");
        pages.add(createAddPage(), "Add");
        pages.add(createSearchPage(), "Search");
        pages.add(createUpdatePage(), "Update");
        pages.add(createDisplayPage(), "Display");
        pages.add(createDeletePage(), "Delete");
        pages.add(createPacePage(), "Pace");

        right.add(pages, BorderLayout.CENTER);
        right.add(createStatusBar(), BorderLayout.SOUTH);

        add(right, BorderLayout.CENTER);

        showPage("Dashboard");
    }

    // ---------------- SIDEBAR ----------------

    private Panel createSidebar() {

        Panel side = new Panel(new BorderLayout());
        side.setBackground(NAVY);
        side.setPreferredSize(new Dimension(205, 0));

        Panel brand = new Panel(new GridLayout(2, 1));
        brand.setBackground(NAVY);
        brand.setPreferredSize(new Dimension(205, 105));

        Label logo = new Label("FITTRACK", Label.CENTER);
        logo.setFont(new Font("Arial", Font.BOLD, 25));
        logo.setForeground(WHITE);

        Label subtitle = new Label(
            "FITNESS ACTIVITY LOG", Label.CENTER
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 10));
        subtitle.setForeground(new Color(170, 190, 220));

        brand.add(logo);
        brand.add(subtitle);

        side.add(brand, BorderLayout.NORTH);

        Panel navigation = new Panel(new GridLayout(7, 1, 0, 10));
        navigation.setBackground(NAVY);

        for (int i = 0; i < navNames.length; i++) {
            navButtons[i] = new NavButton(navNames[i], i);
            navigation.add(navButtons[i]);
        }

        Panel navHolder = new Panel(new BorderLayout());
        navHolder.setBackground(NAVY);
        navHolder.add(navigation, BorderLayout.NORTH);

       Panel navPadding = new Panel(
    new FlowLayout(FlowLayout.CENTER, 8, 12)
);
navPadding.setBackground(NAVY);
navPadding.add(navigation);

side.add(navPadding, BorderLayout.CENTER);
        Label footer = new Label(
            "YOUR FITNESS PARTNER", Label.CENTER
        );
        footer.setFont(new Font("Arial", Font.PLAIN, 10));
        footer.setForeground(new Color(170, 190, 215));
        footer.setPreferredSize(new Dimension(205, 45));

        side.add(footer, BorderLayout.SOUTH);

        return side;
    }

    // ---------------- HEADER ----------------

    private Panel createHeader() {

        Panel header = new Panel(new BorderLayout());
        header.setBackground(WHITE);
        header.setPreferredSize(new Dimension(0, 78));

        Panel titles = new Panel(new GridLayout(2, 1, 0, 2));
        titles.setBackground(WHITE);

        Label title = new Label(
            "  FITNESS ACTIVITY MANAGER"
        );
        title.setFont(new Font("Arial", Font.BOLD, 21));
        title.setForeground(NAVY);

        Label subtitle = new Label(
            "  Good day! Track your movement. Build healthy habits."
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitle.setForeground(GREY);

        titles.add(title);
        titles.add(subtitle);

        header.add(titles, BorderLayout.CENTER);

        Label rightText = new Label(
            "FIT  |  HEALTH  |  PROGRESS   ",
            Label.RIGHT
        );
        rightText.setFont(new Font("Arial", Font.BOLD, 11));
        rightText.setForeground(BLUE);

        header.add(rightText, BorderLayout.EAST);

        return header;
    }

    // ---------------- STATUS BAR ----------------

    private Panel createStatusBar() {

        Panel panel = new Panel(
            new FlowLayout(FlowLayout.LEFT, 15, 7)
        );
        panel.setBackground(NAVY);

        status = new Label("Welcome to FitTrack!");
        status.setFont(new Font("Arial", Font.BOLD, 12));
        status.setForeground(WHITE);

        panel.add(status);

        return panel;
    }

    // ---------------- DASHBOARD ----------------

    private Panel createDashboard() {

        Panel page = new Panel(new BorderLayout(10, 10));
        page.setBackground(BG);

        Panel heading = new Panel(new GridLayout(2, 1, 0, 3));
        heading.setBackground(BG);

        Label title = new Label("  Your Fitness Dashboard");
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(NAVY);

        Label description = new Label(
            "  Overview of your recorded fitness activities."
        );
        description.setFont(new Font("Arial", Font.PLAIN, 12));
        description.setForeground(GREY);

        heading.add(title);
        heading.add(description);

        Panel top = new Panel(new BorderLayout());
        top.setBackground(BG);
        top.add(heading, BorderLayout.CENTER);

        Panel stats = new Panel(new GridLayout(1, 3, 15, 0));
        stats.setBackground(BG);

        countValue = new Label("0", Label.CENTER);
        distanceValue = new Label("0.00 km", Label.CENTER);
        durationValue = new Label("0.00 min", Label.CENTER);

        stats.add(createStatCard(
            "TOTAL ACTIVITIES", countValue, BLUE
        ));

        stats.add(createStatCard(
            "TOTAL DISTANCE", distanceValue, TEAL
        ));

        stats.add(createStatCard(
            "TOTAL DURATION", durationValue, ORANGE
        ));

        Panel upper = new Panel(new BorderLayout(0, 12));
        upper.setBackground(BG);
        upper.add(heading, BorderLayout.NORTH);
        upper.add(stats, BorderLayout.CENTER);

        Panel lower = new Panel(new GridLayout(1, 2, 15, 0));
        lower.setBackground(BG);

        lower.add(new ProgressPanel());
        lower.add(new WorkoutPanel());

        Panel content = new Panel(new BorderLayout(0, 15));
        content.setBackground(BG);
        content.add(upper, BorderLayout.NORTH);
        content.add(lower, BorderLayout.CENTER);

        Panel quickActions = new Panel(
            new FlowLayout(FlowLayout.LEFT, 10, 5)
        );
        quickActions.setBackground(BG);

        Label quickTitle = new Label("Quick Actions:");
        quickTitle.setFont(new Font("Arial", Font.BOLD, 14));
        quickTitle.setForeground(NAVY);

        quickActions.add(quickTitle);
        quickActions.add(new ActionButton(
            "Add Activity", TEAL, WHITE
        ));
        quickActions.add(new ActionButton(
            "View Activities", BLUE, WHITE
        ));
        quickActions.add(new ActionButton(
            "Search Activity", NAVY2, WHITE
        ));

        Panel dashboardBody = new Panel(new BorderLayout(0, 12));
        dashboardBody.setBackground(BG);
        dashboardBody.add(content, BorderLayout.CENTER);
        dashboardBody.add(quickActions, BorderLayout.SOUTH);

        Panel padded = new Panel(new BorderLayout());
        padded.setBackground(BG);
        padded.add(dashboardBody, BorderLayout.CENTER);
        page.add(padded, BorderLayout.CENTER);

        return page;
    }

    // ---------------- STATISTIC CARDS ----------------

    private Panel createStatCard(
        String title, Label value, Color color
    ) {

        Panel card = new Panel(new GridLayout(2, 1, 5, 5));
        card.setBackground(color);

        Label heading = new Label(title, Label.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 12));
        heading.setForeground(WHITE);

        value.setFont(new Font("Arial", Font.BOLD, 26));
        value.setForeground(WHITE);

        card.add(heading);
        card.add(value);

        return card;
    }

    // ---------------- PROGRESS CHART ----------------

    private class ProgressPanel extends Canvas {

        public ProgressPanel() {
            setBackground(WHITE);
            setPreferredSize(new Dimension(300, 260));
        }

        public void paint(Graphics g) {

            Graphics2D g2 = (Graphics2D) g;

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            int w = getWidth();
            int h = getHeight();

            g2.setColor(WHITE);
            g2.fillRoundRect(0, 0, w, h, 18, 18);

            g2.setColor(NAVY);
            g2.setFont(new Font("Arial", Font.BOLD, 17));
            g2.drawString("Progress Over Time", 20, 30);

            int left = 45;
            int right = w - 20;
            int top = 65;
            int bottom = h - 45;

            g2.setColor(BORDER);
            g2.setStroke(new BasicStroke(1));

            for (int i = 0; i < 5; i++) {
                int y = top + i * (bottom - top) / 4;
                g2.drawLine(left, y, right, y);
            }

            Activity[] activities = service.getAllActivities();

            if (activities.length == 0) {
                g2.setColor(GREY);
                g2.setFont(new Font("Arial", Font.PLAIN, 13));
                g2.drawString(
                    "Add activities to see your progress chart.",
                    25, h / 2
                );
                return;
            }

            int number = Math.min(activities.length, 8);
            int chartWidth = right - left;
            int barWidth = Math.max(12, chartWidth / (number * 2));

            double max = 1;

            for (int i = 0; i < number; i++) {
                if (activities[i].getDuration() > max) {
                    max = activities[i].getDuration();
                }
            }

            for (int i = 0; i < number; i++) {

                int x = left + (i * chartWidth / number)
                    + barWidth / 2;

                int barHeight = (int)(
                    activities[i].getDuration()
                    / max * (bottom - top - 10)
                );

                int y = bottom - barHeight;

                g2.setColor(BLUE);
                g2.fillRoundRect(
                    x, y, barWidth, barHeight, 10, 10
                );

                g2.setColor(GREY);
                g2.setFont(new Font("Arial", Font.PLAIN, 9));
                g2.drawString(
                    String.valueOf(i + 1),
                    x + barWidth / 2 - 3,
                    bottom + 17
                );
            }

            g2.setColor(GREY);
            g2.setFont(new Font("Arial", Font.PLAIN, 10));
            g2.drawString(
                "Activities (in recorded order)",
                left, h - 12
            );
        }
    }

    // ---------------- WORKOUT TYPE SUMMARY ----------------

    private class WorkoutPanel extends Canvas {

        public WorkoutPanel() {
            setBackground(WHITE);
            setPreferredSize(new Dimension(300, 260));
        }

        public void paint(Graphics g) {

            Graphics2D g2 = (Graphics2D) g;

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            int w = getWidth();
            int h = getHeight();

            g2.setColor(WHITE);
            g2.fillRoundRect(0, 0, w, h, 18, 18);

            g2.setColor(NAVY);
            g2.setFont(new Font("Arial", Font.BOLD, 17));
            g2.drawString("Workout Types", 20, 30);

            String[] types = {
                "Walking", "Running", "Cycling",
                "Yoga", "Weight Training", "Other"
            };

            Color[] colors = {
                BLUE, TEAL, ORANGE,
                new Color(130, 160, 210),
                new Color(100, 115, 150),
                new Color(180, 190, 205)
            };

            Activity[] activities = service.getAllActivities();
            int[] counts = new int[types.length];

            for (int i = 0; i < activities.length; i++) {
                String type = activities[i].getActivityType();

                for (int j = 0; j < types.length; j++) {
                    if (type.equalsIgnoreCase(types[j])) {
                        counts[j]++;
                        break;
                    }
                }

                if (!isKnownType(type, types)) {
                    counts[5]++;
                }
            }

            int total = activities.length;

            int y = 62;

            for (int i = 0; i < types.length; i++) {

                g2.setColor(colors[i]);
                g2.fillRoundRect(20, y - 10, 13, 13, 4, 4);

                g2.setColor(DARK);
                g2.setFont(new Font("Arial", Font.PLAIN, 12));
                g2.drawString(types[i], 43, y + 1);

                String amount = String.valueOf(counts[i]);

                if (total > 0) {
                    amount += "  (" + (counts[i] * 100 / total) + "%)";
                }

                g2.setColor(GREY);
                g2.drawString(amount, w - 90, y + 1);

                y += 30;
            }

            g2.setColor(BLUE);
            g2.setFont(new Font("Arial", Font.BOLD, 12));
            g2.drawString(
                "Total recorded: " + total,
                20, h - 18
            );
        }

        private boolean isKnownType(String type, String[] types) {
            for (int i = 0; i < types.length; i++) {
                if (type.equalsIgnoreCase(types[i])) {
                    return true;
                }
            }
            return false;
        }
    }

    // ---------------- PAGE DESIGN ----------------

    private Panel createPage(String title) {

        Panel page = new Panel(new BorderLayout(10, 10));
        page.setBackground(BG);

        Label heading = new Label("  " + title);
        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(NAVY);

        Panel top = new Panel(new FlowLayout(FlowLayout.LEFT, 10, 15));
        top.setBackground(BG);
        top.add(heading);

        page.add(top, BorderLayout.NORTH);

        return page;
    }

    private Panel createForm() {

        Panel form = new Panel(new GridLayout(0, 2, 15, 18));
        form.setBackground(WHITE);

        return form;
    }

    private Label addRow(
        Panel form, String name, Component field
    ) {

        Label label = new Label(name);
        label.setFont(new Font("Arial", Font.BOLD, 13));
        label.setForeground(DARK);

        if (field instanceof TextField) {
            ((TextField) field).setFont(
                new Font("Arial", Font.PLAIN, 14)
            );
        }

        if (field instanceof JComboBox) {
            ((JComboBox<?>) field).setFont(
                new Font("Arial", Font.PLAIN, 14)
            );
        }

        form.add(label);
        form.add(field);
        return label;
    }

    private JComboBox<String> createType() {

        String[] activityTypes = {
            "Walking",
            "Running",
            "Cycling",
            "Yoga",
            "Weight Training",
            "Swimming",
            "Hiking",
            "Other"
        };

        JComboBox<String> choice = new JComboBox<>(activityTypes);
        choice.setFont(new Font("Arial", Font.PLAIN, 14));
        choice.setBackground(WHITE);
        choice.setForeground(DARK);
        choice.setSelectedIndex(0);

        return choice;
    }

    private Panel createFormBody(
        Panel form, String buttonName, Color buttonColor
    ) {

        Panel body = new Panel(new BorderLayout(10, 15));
        body.setBackground(BG);

        Panel formHolder = new Panel(new FlowLayout(
            FlowLayout.LEFT, 20, 10
        ));
        formHolder.setBackground(BG);

        form.setPreferredSize(new Dimension(620, 180));
        formHolder.add(form);

        body.add(formHolder, BorderLayout.NORTH);

        Panel buttons = new Panel(
            new FlowLayout(FlowLayout.LEFT, 20, 10)
        );
        buttons.setBackground(BG);

        buttons.add(new ActionButton(
            buttonName, buttonColor, WHITE
        ));

        body.add(buttons, BorderLayout.CENTER);

        return body;
    }

    // ---------------- ADD ACTIVITY ----------------

    private Panel createAddPage() {

        Panel page = createPage("Add New Activity");

        Panel form = createForm();

        addType = createType();
        addDate = new TextField();
        addDistance = new TextField("0");
        addDuration = new TextField();

        addType.addActionListener(this);

        addRow(form, "Activity Type", addType);
        addRow(form, "Date (yyyy-MM-dd)", addDate);
        addDistanceLabel = addRow(form, "Distance (km)", addDistance);
        addRow(form, "Duration (minutes)", addDuration);
        updateDistanceVisibility();

        page.add(
            createFormBody(form, "Save Activity", TEAL),
            BorderLayout.CENTER
        );

        return page;
    }

    // ---------------- SEARCH ACTIVITY ----------------

    

        private Panel createSearchPage() {

    Panel page = createPage("Search Activity");

    Panel content = new Panel(new BorderLayout(10, 15));
    content.setBackground(BG);

    Panel form = new Panel(
        new FlowLayout(FlowLayout.LEFT, 12, 15)
    );
    form.setBackground(WHITE);

    Label label = new Label("Enter Activity ID:");
    label.setFont(new Font("Arial", Font.BOLD, 14));
    label.setForeground(NAVY);

    searchId = new TextField(12);
    searchId.setFont(new Font("Arial", Font.PLAIN, 14));

    form.add(label);
    form.add(searchId);

    Panel buttonPanel = new Panel(
        new FlowLayout(FlowLayout.LEFT, 10, 5)
    );
    buttonPanel.setBackground(BG);
    buttonPanel.add(new ActionButton("Search", BLUE, WHITE));

    searchResult = createTextArea();
    searchResult.setPreferredSize(new Dimension(500, 140));

    Panel resultPanel = new Panel(new BorderLayout());
    resultPanel.setBackground(WHITE);
    resultPanel.add(searchResult, BorderLayout.CENTER);

    content.add(form, BorderLayout.NORTH);
    content.add(buttonPanel, BorderLayout.CENTER);
    content.add(resultPanel, BorderLayout.SOUTH);

    Panel padding = new Panel(new BorderLayout());
    padding.setBackground(BG);
    padding.add(content, BorderLayout.NORTH);

    page.add(padding, BorderLayout.CENTER);

    return page;
}

    // ---------------- UPDATE ACTIVITY ----------------

    private Panel createUpdatePage() {

        Panel page = createPage("Update Activity");

        Panel form = createForm();

        updateId = new TextField();
        updateType = createType();
        updateDate = new TextField();
        updateDistance = new TextField("0");
        updateDuration = new TextField();

        updateType.addActionListener(this);

        addRow(form, "Activity ID", updateId);
        addRow(form, "Activity Type", updateType);
        addRow(form, "Date (yyyy-MM-dd)", updateDate);
        updateDistanceLabel = addRow(form, "Distance (km)", updateDistance);
        addRow(form, "Duration (minutes)", updateDuration);
        updateDistanceVisibility();

        page.add(
            createFormBody(form, "Save Changes", TEAL),
            BorderLayout.CENTER
        );

        return page;
    }

    // ---------------- DISPLAY ACTIVITIES ----------------

    private Panel createDisplayPage() {

        Panel page = createPage("All Activities");

        displayResult = createTextArea();

        Panel body = new Panel(new BorderLayout(10, 10));
        body.setBackground(BG);

        Panel buttons = new Panel(
            new FlowLayout(FlowLayout.LEFT, 15, 10)
        );
        buttons.setBackground(BG);

        buttons.add(new ActionButton(
            "Refresh Activities", BLUE, WHITE
        ));

        buttons.add(new ActionButton(
    "Generate Report", TEAL, WHITE
));

        body.add(buttons, BorderLayout.NORTH);
        body.add(displayResult, BorderLayout.CENTER);

        page.add(body, BorderLayout.CENTER);

        return page;
    }

    // ---------------- DELETE ACTIVITY ----------------

    

       private Panel createDeletePage() {

    Panel page = createPage("Delete Activity");

    Panel content = new Panel(new BorderLayout(10, 15));
    content.setBackground(BG);

    Panel form = new Panel(
        new FlowLayout(FlowLayout.LEFT, 12, 15)
    );
    form.setBackground(WHITE);

    Label label = new Label("Enter Activity ID:");
    label.setFont(new Font("Arial", Font.BOLD, 14));
    label.setForeground(NAVY);

    deleteId = new TextField(12);
    deleteId.setFont(new Font("Arial", Font.PLAIN, 14));

    form.add(label);
    form.add(deleteId);

    Label instruction = new Label(
        "Enter the ID of the activity you want to delete."
    );
    instruction.setFont(new Font("Arial", Font.PLAIN, 12));
    instruction.setForeground(GREY);

    Panel instructionPanel = new Panel(
        new FlowLayout(FlowLayout.LEFT, 12, 5)
    );
    instructionPanel.setBackground(BG);
    instructionPanel.add(instruction);

    Panel buttonPanel = new Panel(
        new FlowLayout(FlowLayout.LEFT, 10, 5)
    );
    buttonPanel.setBackground(BG);
    buttonPanel.add(
        new ActionButton("Confirm Delete", ORANGE, WHITE)
    );

    Panel top = new Panel(new BorderLayout());
    top.setBackground(BG);
    top.add(form, BorderLayout.NORTH);
    top.add(instructionPanel, BorderLayout.CENTER);
    top.add(buttonPanel, BorderLayout.SOUTH);

    content.add(top, BorderLayout.NORTH);

    Panel padding = new Panel(new BorderLayout());
    padding.setBackground(BG);
    padding.add(content, BorderLayout.NORTH);

    page.add(padding, BorderLayout.CENTER);

    return page;
}

    // ---------------- CALCULATE PACE ----------------
    
private Panel createPacePage() {

    Panel page = createPage("Calculate Pace");

    // Compact input section
    Panel form = new Panel(
        new FlowLayout(FlowLayout.LEFT, 15, 15)
    );
    form.setBackground(WHITE);

    Label idLabel = new Label("Activity ID:");
    idLabel.setFont(new Font("Arial", Font.BOLD, 14));
    idLabel.setForeground(NAVY);

    paceId = new TextField(12);
    paceId.setFont(new Font("Arial", Font.PLAIN, 14));
    paceId.setPreferredSize(new Dimension(220, 35));

    form.add(idLabel);
    form.add(paceId);

    // Calculate button
    Panel buttonPanel = new Panel(
        new FlowLayout(FlowLayout.LEFT, 10, 15)
    );
    buttonPanel.setBackground(BG);

    buttonPanel.add(
        new ActionButton("Calculate Pace Result", BLUE, WHITE)
    );

    // Large result display
    paceResult = new Label(
        "Enter an Activity ID to calculate its pace.",
        Label.CENTER
    );

    paceResult.setFont(
        new Font("Arial", Font.BOLD, 22)
    );
    paceResult.setForeground(TEAL);

    Panel resultPanel = new Panel(new BorderLayout());
    resultPanel.setBackground(WHITE);
    resultPanel.setPreferredSize(new Dimension(500, 100));
    resultPanel.add(paceResult, BorderLayout.CENTER);

    // Main layout
    Panel body = new Panel(new BorderLayout(10, 15));
    body.setBackground(BG);

    body.add(form, BorderLayout.NORTH);
    body.add(buttonPanel, BorderLayout.CENTER);
    body.add(resultPanel, BorderLayout.SOUTH);

    page.add(body, BorderLayout.CENTER);

    return page;
}


    // ---------------- TEXT AREA ----------------

    private TextArea createTextArea() {

        TextArea area = new TextArea(
            "", 12, 65, TextArea.SCROLLBARS_VERTICAL_ONLY
        );

        area.setEditable(false);
        area.setBackground(WHITE);
        area.setForeground(DARK);
        area.setFont(new Font("Monospaced", Font.PLAIN, 13));

        return area;
    }

    // ---------------- NAVIGATION ----------------

    

        private void showPage(String name) {

    cardLayout.show(pages, name);

    String[] pageNames = {
        "Dashboard",
        "Add",
        "Search",
        "Update",
        "Display",
        "Delete",
        "Pace"
    };

    for (int i = 0; i < navButtons.length; i++) {
        navButtons[i].setActive(pageNames[i].equals(name));
    }

    updateDashboard();

    if (name.equals("Dashboard")) {
        repaint();
    }
}

    // ---------------- DASHBOARD VALUES ----------------

    private void updateDashboard() {

        if (countValue != null) {

            countValue.setText(
                String.valueOf(service.getActivityCount())
            );

            distanceValue.setText(
                String.format(
                    "%.2f km",
                    service.calculateTotalDistance()
                )
            );

            durationValue.setText(
                String.format(
                    "%.2f min",
                    service.calculateTotalDuration()
                )
            );

            repaint();
        }
    }

    // ---------------- DISPLAY ACTIVITY LIST ----------------

    private void showActivities() {

        Activity[] list = service.getAllActivities();

        String result =
            "ID   ACTIVITY          DATE          DISTANCE   DURATION   PACE\n";

        result +=
            "--------------------------------------------------------------------------\n";

        if (list.length == 0) {
            result += "\nNo activities recorded yet.";
        }

        for (int i = 0; i < list.length; i++) {

            Activity a = list[i];

            String pace = a.hasPace()
                ? String.format(
                    "%.2f min/km",
                    a.calculatePace()
                )
                : "N/A";

            result += String.format(
                "%-4d %-17s %-13s %-10.2f %-10.2f %s\n",
                a.getActivityId(),
                a.getActivityType(),
                a.getDate(),
                a.getDistance(),
                a.getDuration(),
                pace
            );
        }

        displayResult.setText(result);
    }

    private String formatActivity(Activity a) {

        String pace = a.hasPace()
            ? String.format(
                "%.2f min/km",
                a.calculatePace()
            )
            : "Not applicable";

        return "ACTIVITY DETAILS\n"
            + "------------------------------\n"
            + "Activity ID : " + a.getActivityId() + "\n"
            + "Type        : " + a.getActivityType() + "\n"
            + "Date        : " + a.getDate() + "\n"
            + "Distance    : " + a.getDistance() + " km\n"
            + "Duration    : " + a.getDuration() + " minutes\n"
            + "Pace        : " + pace;
    }

    private int readId(TextField field) {
        return Integer.parseInt(field.getText().trim());
    }

    private double readNumber(TextField field) {
        return Double.parseDouble(field.getText().trim());
    }

    private void message(String msg) {
        status.setText(msg);
    }

    // Hide distance for activities where distance does not apply.
    // "Other" keeps the field visible but the distance is optional.
    private boolean distanceApplies(String activityType) {
        return !("Yoga".equalsIgnoreCase(activityType)
              || "Weight Training".equalsIgnoreCase(activityType));
    }
private void updateDistanceVisibility() {

    if (addType != null && addDistanceLabel != null
            && addDistance != null) {

        boolean visible = distanceApplies(
            (String) addType.getSelectedItem()
        );

        addDistanceLabel.setVisible(visible);
        addDistance.setVisible(visible);

        if (!visible) {
            addDistance.setText("0");
        }

        addDistance.getParent().invalidate();
        addDistance.getParent().validate();
        addDistance.getParent().repaint();
    }

    if (updateType != null && updateDistanceLabel != null
            && updateDistance != null) {

        boolean visible = distanceApplies(
            (String) updateType.getSelectedItem()
        );

        updateDistanceLabel.setVisible(visible);
        updateDistance.setVisible(visible);

        if (!visible) {
            updateDistance.setText("0");
        }

        updateDistance.getParent().invalidate();
        updateDistance.getParent().validate();
        updateDistance.getParent().repaint();
    }
}

    // ---------------- BUTTON ACTIONS ----------------

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addType || e.getSource() == updateType) {
            updateDistanceVisibility();
            return;
        }

        String command = e.getActionCommand();

        try {

            if (command.equals("Dashboard")) {
                showPage("Dashboard");
            }

            else if (command.equals("Add Activity")) {
                showPage("Add");
            }

            else if (command.equals("Search Activity")) {
                showPage("Search");
            }

            else if (command.equals("Update Activity")) {
                showPage("Update");
            }

            else if (command.equals("Display Activities")
                    || command.equals("View Activities")) {

                showPage("Display");
                showActivities();
            }

            else if (command.equals("Delete Activity")) {
                showPage("Delete");
            }

            else if (command.equals("Calculate Pace")) {
    showPage("Pace");
}

            else if (command.equals("Calculate Pace Result")) {

                int id = readId(paceId);
                Activity a = service.searchActivity(id);

                if (a == null) {
                    paceResult.setText("Activity ID not found.");
                    message("Please enter an existing Activity ID.");
                } else if (!a.hasPace()) {
                    paceResult.setText(
                        "Pace is not applicable for this activity."
                    );
                    message("Pace cannot be calculated for this activity.");
                } else {
                    double pace = a.calculatePace();

                    paceResult.setFont(new Font("Arial", Font.BOLD, 24));

                    paceResult.setText(
                      String.format("Your Pace: %.2f min/km", pace)
                     ); 
                    message("Pace calculated successfully.");
                }
            }

            else if (command.equals("Save Activity")) {

                boolean added = service.addActivity(
                    (String) addType.getSelectedItem(),
                    addDate.getText().trim(),
                    readNumber(addDistance),
                    readNumber(addDuration)
                );

                if (added) {

                    message("Activity added successfully!");

                    addDate.setText("");
                    addDistance.setText("0");
                    addDuration.setText("");

                    updateDashboard();

                } else {
                    message(
                        "Invalid details or activity limit reached."
                    );
                }
            }

            else if (command.equals("Search")) {

                Activity a = service.searchActivity(
                    readId(searchId)
                );

                if (a == null) {
                    searchResult.setText("Activity not found.");
                } else {
                    searchResult.setText(formatActivity(a));
                }
            }

            else if (command.equals("Save Changes")) {

                boolean updated = service.updateActivity(
                    readId(updateId),
                    (String) updateType.getSelectedItem(),
                    updateDate.getText().trim(),
                    readNumber(updateDistance),
                    readNumber(updateDuration)
                );

                if (updated) {
                    message("Activity updated successfully!");
                    updateDashboard();
                } else {
                    message(
                        "Activity not found or invalid details."
                    );
                }
            }

            else if (command.equals("Refresh Activities")) {

                showActivities();
                message("Activity list refreshed.");
            }

            else if (command.equals("Generate Report")) {

    Activity[] list = service.getAllActivities();

    Reportable report = new ActivityReport();
    report.generateReport(list);

    StringBuilder result = new StringBuilder();

    result.append("========== FITNESS ACTIVITY REPORT ==========\n\n");

    int count = 0;
    double totalDistance = 0;
    double totalDuration = 0;

    for (Activity a : list) {

        if (a != null) {

            count++;
            totalDistance += a.getDistance();
            totalDuration += a.getDuration();

            result.append("Activity ID: ")
                  .append(a.getActivityId()).append("\n");

            result.append("Activity: ")
                  .append(a.getActivityType()).append("\n");

            result.append("Date: ")
                  .append(a.getDate()).append("\n");

            result.append("Distance: ")
                  .append(a.getDistance()).append(" km\n");

            result.append("Duration: ")
                  .append(a.getDuration()).append(" minutes\n");

            result.append("----------------------------------------\n");
        }
    }

    result.append("\nTOTAL ACTIVITIES: ").append(count);
    result.append("\nTOTAL DISTANCE: ").append(totalDistance).append(" km");
    result.append("\nTOTAL DURATION: ").append(totalDuration).append(" minutes");

    displayResult.setText(result.toString());

    message("Fitness report displayed successfully.");
}

            else if (command.equals("Confirm Delete")) {

                boolean deleted = service.deleteActivity(
                    readId(deleteId)
                );

                if (deleted) {

                    message("Activity deleted successfully!");

                    deleteId.setText("");
                    updateDashboard();

                } else {
                    message("Activity ID not found.");
                }
            }

        } catch (NumberFormatException ex) {

            message("Please enter valid numeric values.");

        } catch (Exception ex) {

            message("Please check the entered details.");
        }
    }

    // ---------------- CUSTOM NAVIGATION BUTTON ----------------

    private class NavButton extends Canvas implements MouseListener {

        private String text;
        private int index;
        private boolean active = false;
        private boolean hovering = false;

        NavButton(String text, int index) {

            this.text = text;
            this.index = index;

            setBackground(NAVY2);
            setPreferredSize(new Dimension(180, 48));
            addMouseListener(this);
        }

        public void setActive(boolean value) {
            active = value;
            repaint();
        }

        public void paint(Graphics g) {

            Graphics2D g2 = (Graphics2D) g;

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            int w = getWidth();
            int h = getHeight();

            Color background = active
                ? BLUE
                : (hovering ? NAVY2.brighter() : NAVY2);

            g2.setColor(background);
            g2.fillRoundRect(0, 0, w, h, 12, 12);

            if (active) {
                g2.setColor(TEAL);
                g2.fillRoundRect(0, 5, 5, h - 10, 5, 5);
            }

            g2.setColor(WHITE);
            g2.setFont(new Font("Arial", Font.BOLD, 12));

            FontMetrics fm = g2.getFontMetrics();

            int x = (w - fm.stringWidth(text)) / 2;
            int y = (h - fm.getHeight()) / 2 + fm.getAscent();

            g2.drawString(text, x, y);
        }

        public void mouseClicked(MouseEvent e) {
            actionPerformed(new ActionEvent(
                this,
                ActionEvent.ACTION_PERFORMED,
                text
            ));
        }

        public void mousePressed(MouseEvent e) {}
        public void mouseReleased(MouseEvent e) {}

        public void mouseEntered(MouseEvent e) {
            hovering = true;
            repaint();
        }

        public void mouseExited(MouseEvent e) {
            hovering = false;
            repaint();
        }
    }

    // ---------------- CUSTOM ACTION BUTTON ----------------

    private class ActionButton extends Canvas implements MouseListener {

        private String text;
        private Color buttonColor;
        private Color textColor;
        private boolean hovering = false;

        ActionButton(
            String text,
            Color buttonColor,
            Color textColor
        ) {

            this.text = text;
            this.buttonColor = buttonColor;
            this.textColor = textColor;

            setPreferredSize(new Dimension(150, 42));
            addMouseListener(this);
        }

        public void paint(Graphics g) {

            Graphics2D g2 = (Graphics2D) g;

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            int w = getWidth();
            int h = getHeight();

            Color color = hovering
                ? buttonColor.brighter()
                : buttonColor;

            g2.setColor(color);
            g2.fillRoundRect(0, 0, w, h, 12, 12);

            g2.setColor(textColor);
            g2.setFont(new Font("Arial", Font.BOLD, 12));

            FontMetrics fm = g2.getFontMetrics();

            int x = (w - fm.stringWidth(text)) / 2;
            int y = (h - fm.getHeight()) / 2 + fm.getAscent();

            g2.drawString(text, x, y);
        }

        public void mouseClicked(MouseEvent e) {
            actionPerformed(new ActionEvent(
                this,
                ActionEvent.ACTION_PERFORMED,
                text
            ));
        }

        public void mousePressed(MouseEvent e) {}
        public void mouseReleased(MouseEvent e) {}

        public void mouseEntered(MouseEvent e) {
            hovering = true;
            repaint();
        }

        public void mouseExited(MouseEvent e) {
            hovering = false;
            repaint();
        }
    }

    // ---------------- PANEL PADDING ----------------

    private class EmptyPanel extends Panel {

        private int top, left, bottom, right;

        EmptyPanel(int top, int left, int bottom, int right) {
            this.top = top;
            this.left = left;
            this.bottom = bottom;
            this.right = right;
        }

        public Insets getInsets() {
            return new Insets(top, left, bottom, right);
        }
    }
}
