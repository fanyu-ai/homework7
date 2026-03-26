import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

// 管理员管理类，实现所有题目要求功能
public class AdminPanel {
    // 存储所有注册用户的ArrayList
    private ArrayList<RegisteredUsers> registeredUsersList = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    // 对外公开方法：展示5个操作选项
    public void userManagementOptions() {
        while (true) {
            System.out.println("\n===== 用户管理系统 =====");
            System.out.println("1. 添加新用户");
            System.out.println("2. 查看所有注册用户");
            System.out.println("3. 删除注册用户");
            System.out.println("4. 更新注册用户信息");
            System.out.println("5. 退出系统");
            System.out.print("请输入操作数字：");

            // 处理输入异常
            if (!scanner.hasNextInt()) {
                System.out.println("输入无效！请输入数字！");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine(); // 吸收换行符

            // 根据选择调用对应方法
            switch (choice) {
                case 1:
                    addNewUsers();
                    break;
                case 2:
                    viewRegisteredUsers();
                    break;
                case 3:
                    removeRegisteredUsers();
                    break;
                case 4:
                    updateRegisteredUsers();
                    break;
                case 5:
                    System.out.println("退出系统成功！");
                    return;
                default:
                    System.out.println("输入错误，请输入1-5之间的数字！");
            }
        }
    }

    // 私有方法：添加新用户
    private void addNewUsers() {
        System.out.print("请输入要添加的用户数量：");
        int count = scanner.nextInt();
        scanner.nextLine();

        for (int i = 1; i <= count; i++) {
            System.out.println("\n----- 正在添加第 " + i + " 个用户 -----");

            // 输入基础信息
            System.out.print("输入姓名：");
            String name = scanner.nextLine();
            System.out.print("输入邮箱：");
            String email = scanner.nextLine();
            System.out.print("输入电话：");
            String phone = scanner.nextLine();
            System.out.print("输入密码：");
            String pwd = scanner.nextLine();

            // 创建行程数组（固定3个）
            String[] trips = new String[3];
            for (int j = 0; j < 3; j++) {
                System.out.println("\n--- 第 " + (j + 1) + " 次行程信息 ---");
                System.out.print("输入行程日期：");
                String date = scanner.nextLine();
                System.out.print("输入行程起止点：");
                String location = scanner.nextLine();
                System.out.print("输入车费：");
                String fee = scanner.nextLine();
                System.out.print("输入行程反馈（无则输入NULL）：");
                String feedback = scanner.nextLine();

                // 拼接行程信息
                StringBuilder tripInfo = new StringBuilder();
                tripInfo.append("日期：").append(date)
                        .append(" | 起止点：").append(location)
                        .append(" | 车费：").append(fee)
                        .append(" | 反馈：").append(feedback);
                trips[j] = tripInfo.toString();
            }

            // 创建用户对象并加入集合
            RegisteredUsers user = new RegisteredUsers(name, email, phone, pwd, trips);
            registeredUsersList.add(user);
            System.out.println("用户添加成功！");
        }
    }

    // 私有方法：查看所有用户
    private void viewRegisteredUsers() {
        if (registeredUsersList.isEmpty()) {
            System.out.println("暂无注册用户！");
            return;
        }

        System.out.println("\n===== 所有注册用户 =====");
        for (RegisteredUsers user : registeredUsersList) {
            System.out.println(user);
        }
    }

    // 私有方法：删除用户（使用Iterator）
    private void removeRegisteredUsers() {
        if (registeredUsersList.isEmpty()) {
            System.out.println("暂无用户可删除！");
            return;
        }

        System.out.print("请输入要删除的用户邮箱：");
        String email = scanner.nextLine();
        boolean isFound = false;

        Iterator<RegisteredUsers> iterator = registeredUsersList.iterator();
        while (iterator.hasNext()) {
            RegisteredUsers user = iterator.next();
            if (user.getEmailAddress().equals(email)) {
                iterator.remove();
                isFound = true;
                System.out.println("用户删除成功！");
                break;
            }
        }

        if (!isFound) {
            System.out.println("未找到该邮箱对应的用户！");
        }
    }

    // 私有方法：更新用户信息（回车/0保留原值）
    private void updateRegisteredUsers() {
        if (registeredUsersList.isEmpty()) {
            System.out.println("暂无用户可更新！");
            return;
        }

        System.out.print("请输入要更新的用户邮箱：");
        String email = scanner.nextLine();
        RegisteredUsers targetUser = null;

        // 查找用户
        for (RegisteredUsers user : registeredUsersList) {
            if (user.getEmailAddress().equals(email)) {
                targetUser = user;
                break;
            }
        }

        if (targetUser == null) {
            System.out.println("未找到该用户！");
            return;
        }

        System.out.println("----- 开始更新信息（直接回车保留原值）-----");

        // 更新姓名
        System.out.print("新姓名（原值：" + targetUser.getFullName() + "）：");
        String newName = scanner.nextLine();
        if (!newName.isEmpty()) {
            targetUser.setFullName(newName);
        }

        // 更新电话
        System.out.print("新电话（原值：" + targetUser.getPhoneNumber() + "）：");
        String newPhone = scanner.nextLine();
        if (!newPhone.isEmpty()) {
            targetUser.setPhoneNumber(newPhone);
        }

        // 更新密码
        System.out.print("新密码（原值：" + targetUser.getPassword() + "）：");
        String newPwd = scanner.nextLine();
        if (!newPwd.isEmpty()) {
            targetUser.setPassword(newPwd);
        }

        // 更新行程数组
        System.out.print("是否更新行程信息？(y/n)：");
        String updateTrips = scanner.nextLine();
        if (updateTrips.equalsIgnoreCase("y")) {
            String[] newTrips = new String[3];
            for (int j = 0; j < 3; j++) {
                System.out.println("\n--- 第 " + (j + 1) + " 次新行程 ---");
                System.out.print("日期：");
                String date = scanner.nextLine();
                System.out.print("起止点：");
                String loc = scanner.nextLine();
                System.out.print("车费：");
                String fee = scanner.nextLine();
                System.out.print("反馈：");
                String fb = scanner.nextLine();

                StringBuilder sb = new StringBuilder();
                sb.append("日期：").append(date).append(" | 起止点：").append(loc)
                        .append(" | 车费：").append(fee).append(" | 反馈：").append(fb);
                newTrips[j] = sb.toString();
            }
            targetUser.setLastThreeTrips(newTrips);
        }

        System.out.println("用户信息更新完成！");
    }
}