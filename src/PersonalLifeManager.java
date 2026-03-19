import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class PersonalLifeManager extends JFrame {

    CardLayout cardLayout;
    JPanel mainPanel;

    public PersonalLifeManager() {

        setTitle("Personal Life Manager");
        setSize(900,600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(taskPanel(),"Task");
        mainPanel.add(habitPanel(),"Habit");
        mainPanel.add(expensePanel(),"Expense");
        mainPanel.add(moodPanel(),"Mood");
        mainPanel.add(journalPanel(),"Journal");
        mainPanel.add(quotePanel(),"Quote");

        JPanel menu = new JPanel();

        JButton taskBtn = new JButton("Task Manager");
        JButton habitBtn = new JButton("Habit Tracker");
        JButton expenseBtn = new JButton("Expense Tracker");
        JButton moodBtn = new JButton("Mood Tracker");
        JButton journalBtn = new JButton("Mini Journal");
        JButton quoteBtn = new JButton("Quote");

        menu.add(taskBtn);
        menu.add(habitBtn);
        menu.add(expenseBtn);
        menu.add(moodBtn);
        menu.add(journalBtn);
        menu.add(quoteBtn);

        taskBtn.addActionListener(e -> cardLayout.show(mainPanel,"Task"));
        habitBtn.addActionListener(e -> cardLayout.show(mainPanel,"Habit"));
        expenseBtn.addActionListener(e -> cardLayout.show(mainPanel,"Expense"));
        moodBtn.addActionListener(e -> cardLayout.show(mainPanel,"Mood"));
        journalBtn.addActionListener(e -> cardLayout.show(mainPanel,"Journal"));
        quoteBtn.addActionListener(e -> cardLayout.show(mainPanel,"Quote"));

        add(menu,BorderLayout.NORTH);
        add(mainPanel,BorderLayout.CENTER);

        setVisible(true);
    }

    // TASK MANAGER
    JPanel taskPanel(){

        JPanel panel = new JPanel(new BorderLayout());

        DefaultListModel<String> model = new DefaultListModel<>();
        JList<String> list = new JList<>(model);

        JTextField field = new JTextField(20);

        JButton add = new JButton("Add Task");
        JButton complete = new JButton("Complete");
        JButton delete = new JButton("Delete");

        JPanel top = new JPanel();
        top.add(field);
        top.add(add);

        JPanel bottom = new JPanel();
        bottom.add(complete);
        bottom.add(delete);

        panel.add(top,BorderLayout.NORTH);
        panel.add(new JScrollPane(list),BorderLayout.CENTER);
        panel.add(bottom,BorderLayout.SOUTH);

        add.addActionListener(e -> {
            if(!field.getText().isEmpty()){
                model.addElement(field.getText());
                field.setText("");
            }
        });

        complete.addActionListener(e -> {
            int i = list.getSelectedIndex();
            if(i!=-1){
                String task = model.get(i);
                model.set(i,"✔ "+task);
            }
        });

        delete.addActionListener(e -> {
            int i = list.getSelectedIndex();
            if(i!=-1){
                model.remove(i);
            }
        });

        return panel;
    }

    // HABIT TRACKER
    JPanel habitPanel(){

        JPanel panel = new JPanel(new GridLayout(5,1));

        panel.add(new JLabel("Habit Tracker"));

        JCheckBox ex = new JCheckBox("Exercise");
        JCheckBox read = new JCheckBox("Reading");
        JCheckBox med = new JCheckBox("Meditation");
        JCheckBox study = new JCheckBox("Study");

        panel.add(ex);
        panel.add(read);
        panel.add(med);
        panel.add(study);

        return panel;
    }

    // EXPENSE TRACKER
    JPanel expensePanel(){

        JPanel panel = new JPanel(new BorderLayout());

        DefaultListModel<String> model = new DefaultListModel<>();
        JList<String> list = new JList<>(model);

        JTextField amount = new JTextField(10);

        String[] categories = {"Food","Transport","Shopping","Other"};
        JComboBox<String> box = new JComboBox<>(categories);

        JLabel totalLabel = new JLabel("Total: 0");
        JButton add = new JButton("Add Expense");

        double[] total = {0};

        JPanel input = new JPanel();
        input.add(box);
        input.add(amount);
        input.add(add);

        panel.add(input,BorderLayout.NORTH);
        panel.add(new JScrollPane(list),BorderLayout.CENTER);
        panel.add(totalLabel,BorderLayout.SOUTH);

        add.addActionListener(e -> {

            try{
                double val = Double.parseDouble(amount.getText());
                String cat = (String)box.getSelectedItem();

                model.addElement(cat+" : "+val);

                total[0]+=val;
                totalLabel.setText("Total: "+total[0]);

                amount.setText("");

            }catch(Exception ex){
                JOptionPane.showMessageDialog(panel,"Enter valid amount");
            }

        });

        return panel;
    }

    // MOOD TRACKER
    JPanel moodPanel(){

        JPanel panel = new JPanel(new BorderLayout());

        DefaultListModel<String> model = new DefaultListModel<>();
        JList<String> history = new JList<>(model);

        JButton happy = new JButton("😀 Happy");
        JButton neutral = new JButton("😐 Neutral");
        JButton sad = new JButton("😔 Sad");

        JPanel buttons = new JPanel();
        buttons.add(happy);
        buttons.add(neutral);
        buttons.add(sad);

        panel.add(buttons,BorderLayout.NORTH);
        panel.add(new JScrollPane(history),BorderLayout.CENTER);

        happy.addActionListener(e -> model.addElement("😀 Happy"));
        neutral.addActionListener(e -> model.addElement("😐 Neutral"));
        sad.addActionListener(e -> model.addElement("😔 Sad"));

        return panel;
    }

    // JOURNAL
    JPanel journalPanel(){

        JPanel panel = new JPanel(new BorderLayout());

        JTextArea area = new JTextArea();

        JButton save = new JButton("Save Entry");

        panel.add(new JScrollPane(area),BorderLayout.CENTER);
        panel.add(save,BorderLayout.SOUTH);

        save.addActionListener(e ->
                JOptionPane.showMessageDialog(panel,"Journal saved!")
        );

        return panel;
    }

    // QUOTE GENERATOR
    JPanel quotePanel(){

        JPanel panel = new JPanel(new BorderLayout());

        String[] quotes = {
                "Believe in yourself",
                "Small progress is still progress",
                "Discipline beats motivation",
                "Consistency creates success",
                "Never give up",
                "Andhi toofan se darna kya.... tu woh bawandar hai jisse indra dev bhi darte hai "
        };

        JLabel quoteLabel = new JLabel("Click button for quote",SwingConstants.CENTER);

        JButton generate = new JButton("Generate Quote");

        Random rand = new Random();

        generate.addActionListener(e -> {
            quoteLabel.setText(quotes[rand.nextInt(quotes.length)]);
        });

        panel.add(quoteLabel,BorderLayout.CENTER);
        panel.add(generate,BorderLayout.SOUTH);

        return panel;
    }

    public static void main(String[] args) {
        new PersonalLifeManager();
    }
}