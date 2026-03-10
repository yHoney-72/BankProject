
import java.sql.Timestamp;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Bank {

    private static final String url = "jdbc:mysql://localhost:3306/bank_project";
    private static final String name1 = "root";
    private static final String password = "Asdxxc23@";
    public static final String RESET = "\u001B[0m";
    public static final String GREEN = "\u001B[32m";
    public static final String CYAN = "\u001B[36m";
    public static final String YELLOW = "\u001B[33m";
    public static final String RED = "\u001B[31m";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try (
                Connection con = DriverManager.getConnection(url, name1, password);) {
            while (true) {
                System.out.println(CYAN + "=========BANK SYSTEM=======" + RESET);
                System.out.println(GREEN);
                System.out.println("1: Create account");
                pause(50);

                System.out.println("2. View My Account Details");
                pause(50);
                System.out.println("3: Deposits");
                pause(50);
                System.out.println("4: Withdraw");
                pause(50);
                System.out.println("5. Transfer");
                pause(50);
                System.out.println("6: Check Balance");
                pause(50);
                System.out.println("7: Transaction History ");
                pause(50);
                System.out.println("8: Update details");
                pause(50);
                System.out.println("9: Change account status");
                pause(50);
                System.out.println("10: Reset Pin");
                System.out.print(RESET);

                System.out.println(RED + "0:  exit system" + RESET);
                System.out.println();
                System.out.println(CYAN + "=========BANK SYSTEM=======" + RESET);
                System.out.println("enter choice --");
                int choice;
                try {
                    choice = sc.nextInt();
                    sc.nextLine();
                } catch (InputMismatchException e) {
                    dots();
                    System.out.print("please input correct data");
                    sc.nextLine();
                    System.out.println();
                    continue;
                }
                switch (choice) {
                    case 1:
                        CreatesAcc(con, sc);
                        break;
                    case 2:
                        ViewAcc(con, sc);
                        break;
                    case 3:
                        DepositsAcc(con, sc);
                        break;
                    case 4:
                        WithdrawAcc(con, sc);
                        break;
                    case 6:
                        CheckAcc(con, sc);
                        break;
                    case 7:
                        TransactionAcc(con, sc);
                        break;
                    case 10:
                        ResetPin(con, sc);
                        break;
                    case 0:
                        beautifull("wait a sec", RED + "Existing system " + RESET);
                        sc.close();
                        con.close();
                        return;
                    default:
                        System.out.println("please choose correct chioce");
                }
            }
        } catch (SQLException e) {
            System.out.println("data base error");
            e.printStackTrace();

        }

    }

    public static void CreatesAcc(Connection con, Scanner sc) {
        String pin;
        String conPin;
        String name;
        String contact;
        String add;
        String mail;
        String gov;
        while (true) {
            System.out.println("Enter you name --");
            name = sc.nextLine().trim();
            if (name.isEmpty()) {
                dots();
                System.out.println("please insert name.");

            } else if (!name.matches("[a-zA-Z ]{2,}")) {
                dots();
                System.out.println("please enter correct name.");
            } else {
                break;
            }
        }
        while (true) {
            System.out.println("contact info --");
            contact = sc.nextLine().trim();
            if (contact.isEmpty()) {
                dots();
                System.out.println("please insert contact no.");
            } else if (!contact.matches("[6-9]\\d{9}")) {
                dots();
                System.out.println("please enter valid Indian contact no. ");
            } else {
                break;
            }
        }

        while (true) {
            System.out.println("address--");
            add = sc.nextLine().trim();
            if (add.isEmpty()) {
                dots();
                System.out.println("please insert address.");
            } else if (!add.matches(".*[A-Za-z0-9].*")) {
                System.out.println("Address must contain letters or numbers.");
            } else {
                break;
            }
        }
        while (true) {
            System.out.println(" Gov. Id.--");
            gov = sc.nextLine().trim();
            if (gov.isEmpty()) {
                dots();
                System.out.println("please insert Gov.Id.");
            } else if (!gov.matches("[A-Za-z0-9-]{5,20}")) {
                dots();
                System.out.println("Gov ID must be 5-20 characters (letters, numbers, dash allowed).");
            } else {
                break;
            }
        }
        while (true) {
            System.out.println("enter your email");
            mail = sc.nextLine().trim();
            if (mail.isEmpty()) {
                dots();
                System.out.println("please insert your email.");
            } else if (!mail.matches("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}")) {
                dots();
                System.out.println("please enter valid email.");
            } else {
                break;
            }
        }

        while (true) {
            System.out.println("Enter Pin.");
            pin = sc.nextLine().trim();
            if (pin.isEmpty()) {
                dots();
                System.out.println("please insert Pin.");
            } else if (!pin.matches("\\d{4,6}")) {
                System.out.println("please enter valid pin (with 4 to 6 digits)");
            } else {
                break;
            }
        }
        while (true) {
            System.out.println("Enter your confrim pin.");
            conPin = sc.nextLine().trim();
            if (conPin.isEmpty()) {
                dots();
                System.out.println("please enter your confrim pin.");
            } else if (!conPin.matches("\\d{4,6}")) {
                dots();
                System.out.println("please enter valid pin (with 4 to 6 digits)");
            } else if (!conPin.equals(pin)) {
                dots();
                System.out.println(" enter same pin.");
            } else {
                break;
            }
        }

        String que = "Insert into account(name , pin , mobile_no , gov_id, email, address) values(?,?,?,?,?,?)";
        try (PreparedStatement pstm = con.prepareStatement(que);) {
            pstm.setString(1, name);
            pstm.setString(2, pin);
            pstm.setString(3, contact);
            pstm.setString(4, gov);
            pstm.setString(5, mail);
            pstm.setString(6, add);
            int res = pstm.executeUpdate();
            if (res > 0) {
                beautifull("Wait a sec", GREEN + "Account created successfully." + RESET);
                try (PreparedStatement pstm1 = con
                        .prepareStatement("Select account_no from account order by account_no desc limit 1 ");
                        ResultSet res1 = pstm1.executeQuery();) {
                    while (res1.next()) {
                        int account = res1.getInt("account_no");
                        try {
                            Thread.sleep(300);
                            beautifull("Wait a sec", GREEN + "Getting Account no." + RESET);
                            System.out.println(GREEN + "Your Account no.=" + RESET + account);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }

                }
            } else {
                dots();
                System.out.println(RED + "Account creation failed." + RESET);
            }
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                dots();
                System.out.println(YELLOW + "account already existed" + RESET);
            }
            System.out.println("data base error");
            e.printStackTrace();
        }
    }

    public static void ViewAcc(Connection con, Scanner sc) {

        int account1 = -1;
        String pin = "";
        int j = 1;
        while (j <= 3) {
            System.out.println("enter account_no");
            try {
                account1 = sc.nextInt();
                sc.nextLine();
                if (account1 <= 10000) {
                    System.out.println("Please Enter valid Account No");
                    j++;
                    continue;
                }
                break;
            } catch (InputMismatchException e1) {

                System.out.println("please enter correct account_no.");
                sc.nextLine();
                j++;

            }

        }
        if (j > 3) {
            beautifull("wait a sec", RED + "Try again after some time" + RESET);
            return;
        }

        int i = 1;
        while (i <= 3) {
            System.out.println("Enter pin");
            pin = sc.nextLine().trim();
            if (pin.isEmpty()) {
                System.out.println("please enter pin.");
                i++;
            }
            if (!pin.matches("\\d{4,6}")) {
                System.out.println("please enter valid pin.");
                i++;
            } else {
                break;
            }
        }
        if (i > 3) {
            beautifull("wait a sec", RED + "Try again after some time" + RESET);
        }
        String que = "Select * from account where account_no = ? and pin = ?";

        try (PreparedStatement pstm = con.prepareStatement(que);) {
            pstm.setInt(1, account1);
            pstm.setString(2, pin);

            try (ResultSet res = pstm.executeQuery()) {
                if (res.next()) {
                    String name = res.getString("name");
                    String contact = res.getString("mobile_no");
                    String gov = res.getString("gov_id");
                    String email = res.getString("email");
                    String status = res.getString("status");
                    double balance = res.getDouble("balance");
                    int account = res.getInt("account_no");
                    String created = res.getString("created_at");
                    beautifull("wait a sec", CYAN + "Finding  account details." + RESET);
                    System.out.println("==========================================");
                    System.out.println("              ACCOUNT DETAILS             ");
                    System.out.println("==========================================");

                    System.out.printf("| " + CYAN + "%-15s" + RESET + " : %-22s |\n", "Name", name);
                    System.out.printf("| %-15s : %-22s |\n", "Mobile No", contact);
                    System.out.printf("| %-15s : %-22s |\n", "Gov Id", gov);
                    System.out.printf("| %-15s : %-22s |\n", "Email Id", email);
                    System.out.printf("| " + CYAN + "%-15s" + RESET + " : %-22d |\n", "Account No", account);
                    System.out.printf("| " + CYAN + "%-15s" + RESET + " : %-22.2f |\n", "Balance", balance);
                    System.out.printf("| " + CYAN + "%-15s" + RESET + " : %-22s |\n", "Status", status);
                    System.out.printf("| %-15s : %-22s |\n", "Created At", created);

                    System.out.println("==========================================");
                    System.out.print("Press Enter to return menu");
                    for (int i1 = 0; i1 < 4; i1++) {
                        try {
                            Thread.sleep(60);
                        } catch (InterruptedException e) {

                            e.printStackTrace();
                        }
                        System.out.print(".");
                    }
                    sc.nextLine();
                    System.out.println();
                    System.out.println();

                } else {
                    dots();
                    System.out.println(YELLOW + "Invalid Credentials." + RESET);

                }
            }
        } catch (SQLException e) {
            System.out.println("data base error");
            e.printStackTrace();
        }
    }

    public static void DepositsAcc(Connection con, Scanner sc) {
        int accountno = -1;
        String pin = "";
        int k = 1;
        while (k <= 3) {
            try {
                System.out.println("Enter Account No.");
                accountno = sc.nextInt();
                sc.nextLine();
                if (accountno <= 10000) {
                    System.out.println("Please Enter valid Account No");
                    k++;
                    continue;
                }
                break;

            } catch (InputMismatchException e) {
                System.out.println("Please type correct data.");
                sc.nextLine();
                k++;
            }

        }
        if (k > 3) {
            beautifull("wait a sec", RED + "Try again after some time" + RESET);
            return;
        }
        int i = 1;
        while (i <= 3) {
            System.out.println("Enter pin.");
            pin = sc.nextLine().trim();
            if (pin.isEmpty()) {
                System.out.println("please enter pin ");
                i++;
            } else if (!pin.matches("\\d{4,6}")) {
                System.out.println("please enter valid pin (4-6 digits) ");
                i++;
            } else {
                break;
            }
        }
        if (i > 3) {
            beautifull("wait a sec", "you have used all attempts: try again after a break ");
            return;
        }
        double deposits = -1;
        double balance = -1;
        String que = "Select status , balance  from account where account_no =? and pin = ?";
        try (PreparedStatement ps1 = con.prepareStatement(que)) {
            ps1.setInt(1, accountno);
            ps1.setString(2, pin);
            try (ResultSet rs1 = ps1.executeQuery()) {
                if (rs1.next()) {
                    String status = rs1.getString("status");
                    balance = rs1.getDouble("balance");
                    if (!"active".equalsIgnoreCase(status)) {
                        System.out.println(CYAN + "Account status :" + RESET + status);
                        dots();
                        System.out.println("You can not deposits.");
                        return;
                    } else {
                        int j = 1;
                        while (j <= 3) {
                            try {
                                System.out.println("Enter amount.");
                                deposits = sc.nextDouble();
                                sc.nextLine();
                                if (deposits <= 0 || deposits > 999999) {
                                    System.out.println("Please deposits in range of (1 - 999998)");
                                    j++;
                                    continue;
                                } else {
                                    String que3 = "Update account set balance = balance +? where account_no = ? and pin = ? ";
                                    String que4 = "Insert into transaction_table(account_no, transaction_type, amount, reference_account) values(?,'deposit',?,null)";
                                    try (PreparedStatement ps3 = con.prepareStatement(que3);
                                            PreparedStatement ps4 = con.prepareStatement(que4);) {
                                        con.setAutoCommit(false);
                                        ps3.setDouble(1, deposits);
                                        ps3.setInt(2, accountno);
                                        ps3.setString(3, pin);
                                        ps4.setInt(1, accountno);
                                        ps4.setDouble(2, deposits);
                                        int rws3 = ps3.executeUpdate();
                                        int rws4 = ps4.executeUpdate();
                                        if (rws3 > 0 && rws4 > 0) {
                                            con.commit();
                                            dots();
                                            System.out.println(CYAN + "Successfully Deposits" + RESET);
                                            return;
                                        } else {
                                            con.rollback();
                                            System.out.println(RED + "Transaction Failed" + RESET);
                                        }
                                    } catch (SQLException e) {
                                        con.rollback();
                                        System.out.println(RED + "Database Error" + RESET);
                                        e.printStackTrace();
                                    }
                                }
                            } catch (InputMismatchException e) {
                                System.out.println("Please type correct data.");
                                sc.nextLine();
                                j++;
                            }
                        }
                        if (j > 3) {
                            beautifull("sorry", RED + "Try again after some time" + RESET);
                        }
                    }
                } else {
                    beautifull("wait a sec", RED + "Invalid credentials " + RESET);

                }
            }
        } catch (SQLException e) {
            System.out.println("Database error.");
            e.printStackTrace();
        }

    }

    public static void WithdrawAcc(Connection con, Scanner sc) {
        int accountno = -1;
        String pin = "";
        int k = 1;
        while (k <= 3) {
            try {
                System.out.println("Enter Account No.");
                accountno = sc.nextInt();
                sc.nextLine();
                if (accountno <= 10000) {
                    System.out.println("Please Enter valid Account No");
                    k++;
                    continue;
                }
                break;

            } catch (InputMismatchException e) {
                System.out.println("Please type correct data.");
                sc.nextLine();
                k++;
            }

        }
        if (k > 3) {
            beautifull("wait a sec", RED + "Try again after some time" + RESET);
            return;
        }
        int i = 1;
        while (i <= 3) {
            System.out.println("Enter pin.");
            pin = sc.nextLine().trim();
            if (pin.isEmpty()) {
                System.out.println("please enter pin ");
                i++;
            } else if (!pin.matches("\\d{4,6}")) {
                System.out.println("please enter valid pin (4-6 digits) ");
                i++;
            } else {
                break;
            }
        }
        if (i > 3) {
            beautifull("wait a sec", "you have used all attempts: try again after a break ");
            return;
        }
        double withdraw = -1;
        double balance = -1;
        String que = "Select status , balance  from account where account_no =? and pin = ?";
        try (PreparedStatement ps1 = con.prepareStatement(que)) {
            ps1.setInt(1, accountno);
            ps1.setString(2, pin);
            try (ResultSet rs1 = ps1.executeQuery()) {
                if (rs1.next()) {
                    String status = rs1.getString("status");
                    balance = rs1.getDouble("balance");
                    if (!"active".equalsIgnoreCase(status)) {
                        System.out.println(CYAN + "Account status :" + RESET + status);
                        dots();
                        System.out.println("You can not withdraw.");
                        return;
                    } else {
                        int j = 1;
                        while (j <= 3) {
                            try {
                                System.out.println("Enter amount.");
                                withdraw = sc.nextDouble();
                                sc.nextLine();
                                if (withdraw <= 0) {
                                    System.out.println("Enter valid amount.");
                                    j++;
                                    continue;
                                }
                                if (withdraw > balance) {
                                    System.out.println("Insufficient Balance ");
                                    j++;
                                    continue;
                                } else {
                                    String que3 = "Update account set balance = balance -? where account_no = ? and pin = ? ";
                                    String que4 = "Insert into transaction_table(account_no, transaction_type, amount, reference_account) values(?,'withdraw',?,null)";
                                    try (PreparedStatement ps3 = con.prepareStatement(que3);
                                            PreparedStatement ps4 = con.prepareStatement(que4);) {
                                        con.setAutoCommit(false);
                                        ps3.setDouble(1, withdraw);
                                        ps3.setInt(2, accountno);
                                        ps3.setString(3, pin);
                                        ps4.setInt(1, accountno);
                                        ps4.setDouble(2, withdraw);
                                        int rws3 = ps3.executeUpdate();
                                        int rws4 = ps4.executeUpdate();
                                        if (rws3 > 0 && rws4 > 0) {
                                            con.commit();
                                            dots();
                                            System.out.println(CYAN + "Successfully Withdraw" + RESET);
                                            return;
                                        } else {
                                            con.rollback();
                                            System.out.println(RED + "Transaction Failed" + RESET);
                                        }
                                    } catch (SQLException e) {
                                        con.rollback();
                                        System.out.println(RED + "Database Error" + RESET);
                                        e.printStackTrace();

                                    }
                                }
                            } catch (InputMismatchException e) {
                                System.out.println("Please type correct data.");
                                sc.nextLine();
                                j++;
                            }
                        }
                        if (j > 3) {
                            beautifull("sorry", RED + "Try again after some time" + RESET);
                        }
                    }
                } else {
                    beautifull("wait a sec", RED + "Invalid credentials " + RESET);

                }
            }
        } catch (SQLException e) {
            System.out.println("Database error.");
            e.printStackTrace();
        }

    }

    public static void CheckAcc(Connection con, Scanner sc) {

        int accountno = -1;
        String pin = "";
        int j = 1;
        while (j <= 3) {
            try {
                System.out.println("Enter Account No.");
                accountno = sc.nextInt();
                sc.nextLine();
                if (accountno <= 10000) {
                    System.out.println("Please Enter valid Account No");
                    j++;
                    continue;
                }
                break;

            } catch (InputMismatchException e) {
                System.out.println("Please type correct data.");
                sc.nextLine();
                j++;
            }

        }
        if (j > 3) {
            beautifull("wait a sec", RED + "Try again after some time" + RESET);
            return;
        }
        int i = 1;
        while (i <= 3) {
            System.out.println("Enter pin.");
            pin = sc.nextLine().trim();
            if (pin.isEmpty()) {
                System.out.println("please enter pin ");
                i++;
            } else if (!pin.matches("\\d{4,6}")) {
                System.out.println("please enter valid pin (4-6 digits) ");
                i++;
            } else {
                break;
            }
        }
        if (i > 3) {
            beautifull("wait a sec", "you have used all attempts: try again after a break ");
            return;
        }
        double balance = 0.0;
        String status = "";
        String que = "Select status , balance from account where account_no = ? and pin = ?";
        try (PreparedStatement ps = con.prepareStatement(que)) {
            ps.setInt(1, accountno);
            ps.setString(2, pin);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    status = rs.getString("status");
                    balance = rs.getDouble("balance");
                    if (!"active".equalsIgnoreCase(status)) {
                        beautifull("wait a sec", RED + "Account Status" + RESET + status);
                        dots();
                        System.out.println("you can not check balance.");
                    } else {
                        beautifull("Balance check", YELLOW + "Balance Retrieved:" + RESET);
                        dots();
                        System.out.println(CYAN + "Your Balance : " + RESET + balance + "/-");
                    }
                } else {
                    System.out.println(RED + "Invalid Credentials" + RESET);
                }
            }
        } catch (SQLException e) {
            System.out.println(RED + "DataBase Error" + RESET);
            e.printStackTrace();

        }

    }

    public static void TransactionAcc(Connection con, Scanner sc) {
        int accountno = -1;
        String pin = "";
        int j = 1;
        while (j <= 3) {
            try {
                System.out.println("Enter Account No.");
                accountno = sc.nextInt();
                sc.nextLine();
                if (accountno <= 10000) {
                    System.out.println("Please Enter valid Account No");
                    j++;
                    continue;
                }
                break;

            } catch (InputMismatchException e) {
                System.out.println("Please type correct data.");
                sc.nextLine();
                j++;
            }

        }
        if (j > 3) {
            beautifull("wait a sec", RED + "Try again after some time" + RESET);
            return;
        }
        int i = 1;
        while (i <= 3) {
            System.out.println("Enter pin.");
            pin = sc.nextLine().trim();
            if (pin.isEmpty()) {
                System.out.println("please enter pin ");
                i++;
            } else if (!pin.matches("\\d{4,6}")) {
                System.out.println("please enter valid pin (4-6 digits) ");
                i++;
            } else {
                break;
            }
        }
        if (i > 3) {
            beautifull("wait a sec", "you have used all attempts: try again after a break ");
            return;
        }

        String que1 = "Select account_no from account where account_no = ? and pin = ? ";
        boolean found = false;
        int count = 1;
        try (PreparedStatement ps1 = con.prepareStatement(que1)) {
            ps1.setInt(1, accountno);
            ps1.setString(2, pin);
            try (ResultSet rs1 = ps1.executeQuery()) {
                if (rs1.next()) {
                    String que2 = "Select * from transaction_table where account_no = ?";
                    try (PreparedStatement ps2 = con.prepareStatement(que2)) {
                        ps2.setInt(1, accountno);
                        try (ResultSet rs2 = ps2.executeQuery()) {
                            System.out.println();
                            beautifull("Wait a sec", CYAN + "Finding Transaction Details" + RESET);
                            System.out.println("====================================================");
                            System.out.println("                TRANSACTION DETAILS                 ");
                            System.out.println("====================================================");
                            while (rs2.next()) {
                                found = true;
                                int id = rs2.getInt("transaction_id");
                                int acc = rs2.getInt("account_no");
                                String type = rs2.getString("transaction_type");
                                Timestamp ts = rs2.getTimestamp("transaction_time");
                                int ref = rs2.getInt("reference_account");

                                System.out.printf("|" + GREEN + " Transaction No: #%-31d " + RESET + "|\n", count);
                                System.out.printf("| " + CYAN + "%-18s" + RESET + " : %-27s |\n", "Account No.", acc);
                                System.out.printf("| " + CYAN + "%-18s" + RESET + " : %-27s |\n", "Transaction-id", id);
                                System.out.printf("| " + CYAN + "%-18s" + RESET + " : %-27s |\n", "Transaction-Type",
                                        type);
                                System.out.printf("| %-18s : %-27s |\n", "Transaction-Time", ts);
                                System.out.printf("| " + CYAN + "%-18s" + RESET + " : %-27s |\n", "Reference account",
                                        ref);
                                System.out.println("|--------------------------------------------------|");
                                count++;

                            }
                            if (!found) {
                                System.out.println(YELLOW + "No Transactions yet.");
                            } else {
                                System.out.println("====================================================");
                            }
                            System.out.print("Press Enter to return menu");
                            for (int i1 = 0; i1 < 4; i1++) {
                                try {
                                    Thread.sleep(60);
                                } catch (InterruptedException e) {

                                    e.printStackTrace();
                                }
                                System.out.print(".");
                            }
                            sc.nextLine();
                            System.out.println();
                            System.out.println();

                        }

                    }
                } else {
                    System.out.println(RED + "Invalid Credentials" + RESET);
                    return;
                }
            }
        } catch (SQLException e) {
            System.out.println("data base error");
            e.printStackTrace();
        }

    }

    public static void ResetPin(Connection con, Scanner sc) {
        int i = 1;
        int account = -1;
        String cont = "";
        String status = "";

        while (i <= 3) {

            try {
                System.out.println("Enter Account NO.");
                account = sc.nextInt();
                sc.nextLine();
                if (account <= 10000) {
                    System.out.println("Invalid account no:");
                    i++;
                    if (i <= 3) {
                        beautifull("wait a sec", "you have " + (4 - i) + " attempt left");
                        continue;
                    } else {
                        break;
                    }
                }
            } catch (InputMismatchException e) {
                System.out.println("Please type correct data.");
                sc.nextLine();
                i++;
                if (i <= 3) {
                    beautifull("wait a sec", "you have " + (4 - i) + " attempt left");
                    continue;
                } else {
                    break;
                }

            }
            System.out.println("Enter contact no .");
            int k = 1;
            while (k <= 3) {
                cont = sc.nextLine().trim();
                if (cont.isEmpty()) {
                    dots();
                    System.out.println("please insert contact no.");
                    k++;
                    if (k <= 3) {
                        System.out.println("you have " + RED + (4 - k) + RESET + " attempt left");
                    } else {
                        System.out.println(RED + "You have used all attempts." + RESET);
                        return;
                    }

                } else if (!cont.matches("\\d{10}")) {
                    dots();
                    System.out.println("please enter valid  contact no. ");

                    k++;
                    if (k <= 3) {
                        System.out.println("you have " + RED + (4 - k) + RESET + " attempt left");
                    } else {
                        System.out.println(RED + "You have used all attempts." + RESET);
                        return;
                    }

                } else {
                    break;
                }

            }
            boolean pinmatched = false;
            String pin2 = "";
            String conPin = "";
            String pin = "";
            String db = "Select pin ,status from account where account_no= ? and mobile_no = ?";
            try (
                    PreparedStatement ps = con.prepareStatement(db);) {
                ps.setInt(1, account);
                ps.setString(2, cont);
                try (ResultSet rs = ps.executeQuery();) {
                    if (rs.next()) {
                        status = rs.getString("status");
                        if (!"active".equalsIgnoreCase(status)) {
                            System.out.println("Your account is:" + status);
                            beautifull("wait a sec", RED + "You can not change pin" + RESET);
                            return;
                        }
                        String dbpin = rs.getString("pin");
                        int j = 1;
                        while (j <= 3) {
                            System.out.println("Enter old pin.");
                            pin = sc.nextLine();
                            if (pin.isEmpty()) {
                                System.out.println("Please enter old pin.");
                                j++;
                                if (j <= 3) {
                                    System.out.println("You have " + RED + (4 - j) + RESET + " attempt left");
                                } else {
                                    System.out.println(RED + "You have used all attempts." + RESET);
                                }

                                continue;
                            } else if (!pin.matches("\\d{4,6}")) {
                                System.out.println("please input valid pin.");
                                j++;
                                if (j <= 3) {
                                    System.out.println("You have " + RED + (4 - j) + RESET + " attempt left");
                                } else {
                                    System.out.println(RED + "You have used all attempts." + RESET);
                                }

                                continue;
                            }

                            if (pin.equals(dbpin)) {

                                beautifull("wait a sec", "Pin matches ");
                                pinmatched = true;
                                break;

                            } else {
                                beautifull("wait a sec", RED + "You have entered incorrect pin" + RESET);
                                j++;
                                if (j < 4) {
                                    System.out.println("You have " + RED + (4 - j) + RESET + " attempt left");
                                } else {
                                    String que = "Update account set status = 'freeze' where account_no = ?";
                                    try (
                                            PreparedStatement ps1 = con.prepareStatement(que);) {
                                        ps1.setInt(1, account);
                                        int rs3 = ps1.executeUpdate();
                                        {
                                            if (rs3 > 0) {
                                                System.out.println("Account Freeze");
                                                System.out.println(YELLOW
                                                        + "For Changingg to active status, contact to bank " + RESET);
                                            }
                                        }

                                    } catch (SQLException e) {
                                        System.out.println("data base error");
                                        e.printStackTrace();
                                    }
                                    return;
                                }

                            }

                        }
                        if (!pinmatched) {
                            break;
                        }
                        while (true) {
                            System.out.println("Enter New Pin.");
                            pin2 = sc.nextLine().trim();
                            if (pin2.isEmpty()) {
                                dots();
                                System.out.println("please insert Pin.");
                                continue;
                            } else if (!pin2.matches("\\d{4,6}")) {
                                System.out.println("please enter valid pin (with 4 to 6 digits)");
                                continue;
                            }
                            if (pin2.equals(dbpin)) {
                                beautifull("wait a sec", "you have enter same pin");
                                continue;
                            } else {
                                while (true) {
                                    System.out.println("Enter your confrim pin.");
                                    conPin = sc.nextLine().trim();
                                    if (conPin.isEmpty()) {
                                        dots();
                                        System.out.println("please enter your confrim pin.");
                                    } else if (!conPin.matches("\\d{4,6}")) {
                                        dots();
                                        System.out.println("please enter valid pin (with 4 to 6 digits)");
                                    } else if (!conPin.equals(pin2)) {
                                        dots();
                                        System.out.println("Enter same pin.");
                                    } else {
                                        break;
                                    }
                                }

                                String qu2 = "Update account Set pin = ? where account_no = ?";

                                try (PreparedStatement ps2 = con.prepareStatement(qu2);) {
                                    ps2.setString(1, pin2);
                                    ps2.setInt(2, account);
                                    int rw2 = ps2.executeUpdate();
                                    if (rw2 > 0) {
                                        System.out.println(CYAN + "Pin updated successfully" + RESET);
                                        System.out.println(YELLOW + "Your new pin:" + RESET + pin2);
                                        return;
                                    }

                                } catch (SQLException e) {
                                    System.out.println("data base error");
                                    e.printStackTrace();
                                }

                            }

                        }

                    } else {
                        System.out.println(RED + "Invalid credentials" + RESET);
                        i++;
                        if (i <= 3) {
                            System.out.println("You have " + RED + (4 - i) + RESET + " attempt left");
                        }
                        continue;
                    }
                }
            } catch (SQLException e) {
                System.out.println("data base error");
                e.printStackTrace();
            }

        }
        if (i > 3)

        {
            beautifull("wait a sec", RED + "You have used all attempts." + RESET);

        }

    }

    public static void beautifull(String msg, String res) {

        System.out.print(msg);
        for (int i = 0; i < 4; i++) {
            System.out.print(".");
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.print("\r" + " ".repeat(msg.length() + 4));
        System.out.print("\r");
        System.out.println(res);

    }

    public static void dots() {
        for (int i = 0; i < 4; i++) {
            System.out.print(".");
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {

                e.printStackTrace();
            }
        }
        System.out.print("\r" + " ".repeat(4));
        System.out.print("\r");
    }

    public static void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
        }
    }

}