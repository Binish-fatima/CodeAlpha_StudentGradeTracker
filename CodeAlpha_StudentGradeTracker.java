import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

 class StudentGradeTracker extends JFrame {

    // ================= Student Class =================
    static class Student {
        private String name;
        private double score;

        public Student(String name, double score) {
            this.name = name;
            this.score = score;
        }

        public String getName() {
            return name;
        }

        public double getScore() {
            return score;
        }

        public String getGrade() {
            if (score >= 90)
                return "A";
            else if (score >= 80)
                return "B";
            else if (score >= 70)
                return "C";
            else if (score >= 60)
                return "D";
            else
                return "F";
        }
    }

    // ================= Data =================
    private final ArrayList<Student> students = new ArrayList<>();

    // ================= GUI Components =================
    private JTextField txtName;
    private JTextField txtScore;

    private JTable table;
    private DefaultTableModel model;

    private JLabel lblAverage;
    private JLabel lblHighest;
    private JLabel lblLowest;
    private JLabel lblTotal;

    // ================= Constructor =================
     StudentGradeTracker(){

        setTitle("Student Grade Tracker");
        setSize(850, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10,10));

        // ===== Title =====
        JLabel title = new JLabel("STUDENT GRADE TRACKER", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(new Color(25,25,112));
        add(title, BorderLayout.NORTH);

        // ===== Input Panel =====
        JPanel inputPanel = new JPanel(new GridLayout(3,2,10,10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Student Information"));

        inputPanel.add(new JLabel("Student Name:"));
        txtName = new JTextField();
        inputPanel.add(txtName);

        inputPanel.add(new JLabel("Score (0-100):"));
        txtScore = new JTextField();
        inputPanel.add(txtScore);

        JButton btnAdd = new JButton("Add Student");
        JButton btnDelete = new JButton("Delete Student");

        inputPanel.add(btnAdd);
        inputPanel.add(btnDelete);

        add(inputPanel, BorderLayout.WEST);

        // ===== Table =====
        model = new DefaultTableModel();
        model.addColumn("Name");
        model.addColumn("Score");
        model.addColumn("Grade");

        table = new JTable(model);
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // ===== Bottom Panel =====
        JPanel bottom = new JPanel(new BorderLayout());

        JPanel statsPanel = new JPanel(new GridLayout(4,1));

        lblAverage = new JLabel("Average : 0");
        lblHighest = new JLabel("Highest : 0");
        lblLowest = new JLabel("Lowest : 0");
        lblTotal = new JLabel("Total Students : 0");

        lblAverage.setFont(new Font("Arial", Font.BOLD,15));
        lblHighest.setFont(new Font("Arial", Font.BOLD,15));
        lblLowest.setFont(new Font("Arial", Font.BOLD,15));
        lblTotal.setFont(new Font("Arial", Font.BOLD,15));

        statsPanel.add(lblAverage);
        statsPanel.add(lblHighest);
        statsPanel.add(lblLowest);
        statsPanel.add(lblTotal);

        bottom.add(statsPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();

        JButton btnStatistics = new JButton("Show Statistics");
        JButton btnClear = new JButton("Clear Fields");
        JButton btnExit = new JButton("Exit");

        buttonPanel.add(btnStatistics);
        buttonPanel.add(btnClear);
        buttonPanel.add(btnExit);

        bottom.add(buttonPanel, BorderLayout.SOUTH);

        add(bottom, BorderLayout.SOUTH);

        // ===== Add Button =====
        btnAdd.addActionListener(e -> addStudent());

        // ===== Delete Button =====
        btnDelete.addActionListener(e -> deleteStudent());

        // ===== Statistics Button =====
        btnStatistics.addActionListener(e -> updateStatistics());

        // ===== Clear =====
        btnClear.addActionListener(e -> {
            txtName.setText("");
            txtScore.setText("");
            txtName.requestFocus();
        });

        // ===== Exit =====
        btnExit.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    // ================= Add Student =================
    private void addStudent() {

        String name = txtName.getText().trim();
        String scoreText = txtScore.getText().trim();

        if(name.isEmpty() || scoreText.isEmpty()){
            JOptionPane.showMessageDialog(this,
                    "Please fill all fields.");
            return;
        }

        double score;

        try{
            score = Double.parseDouble(scoreText);
        }
        catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(this,
                    "Score must be numeric.");
            return;
        }

        if(score<0 || score>100){
            JOptionPane.showMessageDialog(this,
                    "Score must be between 0 and 100.");
            return;
        }

        Student s = new Student(name,score);

        students.add(s);

        model.addRow(new Object[]{
                s.getName(),
                s.getScore(),
                s.getGrade()
        });

        txtName.setText("");
        txtScore.setText("");

        updateStatistics();

        JOptionPane.showMessageDialog(this,
                "Student Added Successfully.");
    }
        // ================= Delete Student =================
    private void deleteStudent() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a student from the table.");
            return;
        }

        students.remove(row);
        model.removeRow(row);

        updateStatistics();

        JOptionPane.showMessageDialog(this,
                "Student Deleted Successfully.");
    }

    // ================= Update Statistics =================
    private void updateStatistics() {

        if (students.isEmpty()) {

            lblAverage.setText("Average : 0");
            lblHighest.setText("Highest : 0");
            lblLowest.setText("Lowest : 0");
            lblTotal.setText("Total Students : 0");

            return;
        }

        double total = 0;
        double highest = students.get(0).getScore();
        double lowest = students.get(0).getScore();

        String highestName = students.get(0).getName();
        String lowestName = students.get(0).getName();

        for (Student s : students) {

            total += s.getScore();

            if (s.getScore() > highest) {
                highest = s.getScore();
                highestName = s.getName();
            }

            if (s.getScore() < lowest) {
                lowest = s.getScore();
                lowestName = s.getName();
            }
        }

        double average = total / students.size();

        lblAverage.setText(String.format("Average : %.2f", average));
        lblHighest.setText(String.format("Highest : %.2f (%s)", highest, highestName));
        lblLowest.setText(String.format("Lowest : %.2f (%s)", lowest, lowestName));
        lblTotal.setText("Total Students : " + students.size());
    }

    // ================= Main Method =================
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new StudentGradeTracker());

    }

}