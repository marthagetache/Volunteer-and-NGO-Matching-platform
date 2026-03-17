import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.StringReader;

public class LexerGUI {
    public static void main(String[] args) {
        // 1. Setup the Frame
        JFrame frame = new JFrame("Compiler Design - Lexical Analyzer GUI");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setLayout(new BorderLayout(10, 10));

        // 2. Input Area
        JTextArea inputArea = new JTextArea(12, 50);
        inputArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        inputArea.setBorder(BorderFactory.createTitledBorder("Source Code Input"));
        
        // 3. Output Table (Cleaner than plain text)
        String[] columnNames = {"Lexeme (Value)", "Token Type", "Token ID"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
        JTable outputTable = new JTable(tableModel);
        outputTable.setFillsViewportHeight(true);

        // 4. Buttons
        JButton analyzeBtn = new JButton("Run Analysis");
        JButton clearBtn = new JButton("Clear All");
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(analyzeBtn);
        buttonPanel.add(clearBtn);

        // 5. Analysis Logic
        analyzeBtn.addActionListener(e -> {
            tableModel.setRowCount(0); // Clear previous results
            String input = inputArea.getText();
            MyLexer lexer = new MyLexer(new StringReader(input));
            
            try {
                while (true) {
                    Token t = lexer.getNextToken();
                    if (t.kind == 0) break; // End of File
                    
                    // Get token type name from the generated constants
                    String typeName = MyLexerConstants.tokenImage[t.kind].replace("\"", "");
                    tableModel.addRow(new Object[]{t.image, typeName, t.kind});
                }
            } catch (TokenMgrError err) {
                JOptionPane.showMessageDialog(frame, "Lexical Error: " + err.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        clearBtn.addActionListener(e -> {
            inputArea.setText("");
            tableModel.setRowCount(0);
        });

        // 6. Assemble the GUI
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, 
                new JScrollPane(inputArea), new JScrollPane(outputTable));
        splitPane.setDividerLocation(250);

        frame.add(splitPane, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        // Center on screen and show
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}