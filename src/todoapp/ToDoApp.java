package todoapp;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.time.format.*;


public class ToDoApp extends JFrame {
	private DefaultListModel<String> taskListModel;
	private JList<String> taskList;
	private JTextField taskField;
	private JSpinner deadlineSpinner;
	private JButton addButton,deleteButton,completeButton;
	public ToDoApp() {
		setTitle("TO-DO-LIST APP");
		setSize(600,400);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		taskListModel=new DefaultListModel<>();
		taskList=new JList<>(taskListModel);
		taskField=new JTextField(15);
		SpinnerDateModel datemodel=new SpinnerDateModel(new Date(),null,null,java.util.Calendar.MINUTE);
		deadlineSpinner=new JSpinner(datemodel);
		JSpinner.DateEditor dateEditor=new JSpinner.DateEditor(deadlineSpinner,"yyyy-MM-dd HH:mm");
		deadlineSpinner.setEditor(dateEditor);
		
		addButton=new JButton("Add Task");
		deleteButton=new JButton("Delete Task");
		completeButton=new JButton("Mark Completed");
		
		JPanel panel=new JPanel(new FlowLayout());
		panel.add(new JLabel("Task:"));
		panel.add(taskField);
		panel.add(new JLabel("Deadline:"));
		panel.add(deadlineSpinner);
		panel.add(addButton);
		panel.add(deleteButton);
		panel.add(completeButton);
		
		JScrollPane scrollPane=new JScrollPane(taskList);
		add(panel,BorderLayout.NORTH);
		add(scrollPane,BorderLayout.CENTER);
		addButton.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				String task=taskField.getText().trim();
				Date deadlineDate=(Date)deadlineSpinner.getValue();
				SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd HH:mm");
				String deadline=sdf.format(deadlineDate);
				if(!task.isEmpty()) {
					String taskEntry=task+"|Deadline: "+deadline;
					taskListModel.addElement(taskEntry);
					taskField.setText("");
				}else {
					JOptionPane.showMessageDialog(null,"Enter a Task..!");
				}
			}
		});
		deleteButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int selectedIndex=taskList.getSelectedIndex();
				if(selectedIndex!=-1) {
					taskListModel.remove(selectedIndex);
				}else {
					JOptionPane.showMessageDialog(null, "Select a task to delete!");
				}
			}
		});
		completeButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int selectedIndex=taskList.getSelectedIndex();
				if (selectedIndex != -1) {
                    String selectedTask = taskListModel.get(selectedIndex);
                    if (!selectedTask.contains(" [Completed]")) { 
                        String completedTask = selectedTask + "  [Completed]";
                        taskListModel.set(selectedIndex, completedTask);
                    }
                } else {
					JOptionPane.showMessageDialog(null,"select a task to mark completed!");
				}
			}
		});
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SwingUtilities.invokeLater(new Runnable(){
			public void run() {
				new ToDoApp().setVisible(true);
			}
		});
	}
}
