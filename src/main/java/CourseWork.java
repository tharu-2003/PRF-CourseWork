
import java.util.*;

public class CourseWork{

    static Scanner input = new Scanner(System.in);
    static String myUserName = "Tharusha";
    static String myPassword = "1234";

    static String[][] add = new String[100][2];
    static int supplierCount =0;

    static String[] itemCategory = new String[100];
    static int itemCategoriesCount =0;

    static String[][] addItem = new String[100][6];
    static int itemCount = 0;


    public static void rankItemsUnitPrice(){

        String[][] rankedItems = new String[itemCount][6];

        for (int i = 0; i < itemCount; i++) {

            rankedItems[i] = addItem[i];
        }

        for (int i = 0; i < (rankedItems.length - 1); i++) {
            for (int j = 0; j < (rankedItems.length - i - 1); j++) {

                int price1 = Integer.parseInt(rankedItems[j][4]);   // converting String to int so that we can compare the int values to rank them from lowest to highest
                int price2 = Integer.parseInt(rankedItems[j + 1][4]);

                if (price1 > price2) {

                    String[] temp = rankedItems[j];
                    rankedItems[j] = rankedItems[j + 1];
                    rankedItems[j + 1] = temp;
                }
            }
        }

        System.out.println("+---------------+----------------+----------------+-----------------+---------------+---------------+");
        System.out.println("|      SID      |      CODE      |      DESC      |      PRICE      |      QTY      |      CAT      |");
        System.out.println("+---------------+----------------+----------------+-----------------+---------------+---------------+");

        for (int i = 0; i < rankedItems.length; i++) {

            System.out.printf("|     %-10s|      %-10S|      %-10s|%10s.0     |%10s     |%10S     |%n", rankedItems[i][1], rankedItems[i][0], rankedItems[i][3], rankedItems[i][5], rankedItems[i][4], rankedItems[i][2]);
        }

        System.out.println("+---------------+----------------+----------------+-----------------+---------------+---------------+");

        System.out.print("Do you want to go to Stock Management (y/n) ");
        String cho = input.next();

        if(cho.equals("y") || cho.equals("Y")){
            stockManagement();

        }else if(cho.equals("n") || cho.equals("N")){
            System.exit(0);
        }



    }
    public static void printRankItemsUnitPrice(){
        clearConsole();
        System.out.println("\n+-----------------------------------------------------------------------+");
        System.out.println("|\t\t\t   RANKED UNIT PRICE       \t\t\t|");
        System.out.println("+-----------------------------------------------------------------------+");
    }

    public static void viewItems(){

        int count =0;

        L4:	for (int i = 0; i < itemCategoriesCount; i++){
            System.out.println("\n" + itemCategory[i] + ":");


            for (int j = 0; j < itemCount; j++){

                if(addItem[j][2].equals(itemCategory[i])){

                    System.out.println("+---------------+----------------+----------------+-----------------+---------------+");
                    System.out.println("|      SID      |      CODE      |      DESC      |      PRICE      |      QTY      |");
                    System.out.println("+---------------+----------------+----------------+-----------------+---------------+");

                    System.out.printf("|     %-10s|      %-10S|      %-10S|%10s.0     |%10S     |%n",addItem[j][1],addItem[j][0],addItem[j][3],addItem[j][5],addItem[j][4]);

                    System.out.println("+---------------+----------------+----------------+-----------------+---------------+");

                    count++;
                }
            }

            if(count == 0){
                System.out.println("This item category dosen't add items");
            }
        }
        System.out.print("\nDo you want to go stock Management page?(Y/N) ");
        String cho = input.next();

        if(cho.equals("y") || cho.equals("Y")){
            stockManagement();

        }else if(cho.equals("n") || cho.equals("N")){
            System.exit(0);
        }

    }
    public static void printViewItems(){
        clearConsole();
        System.out.println("\n+-----------------------------------------------------------------------+");
        System.out.println("|\t\t\t     VIWE ITEMS         \t\t\t|");
        System.out.println("+-----------------------------------------------------------------------+");
    }

    public static void getItemsSupplierWiseList(String supplierId){

        int equalCount = 0;

        System.out.println("+---------------------+----------------+------------------+-----------------+----------------+");
        System.out.println("|      ITEM CODE      |   DESCRIPTION  |    UNIT PRICE    |   QTY ON HAND   |    CATEGORY    |");
        System.out.println("+---------------------+----------------+------------------+-----------------+----------------+");

        for (int e = 0; e < itemCount; e++){

            if(supplierId.equals(addItem[e][1])){
                equalCount++;

                System.out.printf("|\t    %-10s|\t     %-10S|%10s.0\t  |%10s\t    |\t    %-10s|%n",addItem[e][0],addItem[e][3],addItem[e][4],addItem[e][5],addItem[e][2]);
            }
        }
        System.out.println("+---------------------+----------------+------------------+-----------------+----------------+");

        if(equalCount == 0){
            System.out.println("You are not added item.please add the item");
            addItem();
        }
        System.out.print("search successfilly! Do you want to another search?(Y/N) ");
        String cho = input.next();

        if(cho.equals("y") || cho.equals("Y")){
            chekSupplierId();

        }else if(cho.equals("n") || cho.equals("N")){
            stockManagement();
        }

    }
    public static void chekSupplierId(){
        int equalCount = 0;

        boolean ok= true;
        while (ok){
            System.out.print("\nSupplier ID : ");
            String supplierId = input.next();

            for (int l = 0; l < supplierCount; l++){

                if(supplierId.equals(add[l][0])){

                    equalCount++;
                    System.out.println("Supplier Name : "+add[l][1]);
                    getItemsSupplierWiseList(supplierId);
                }
            }

            if(equalCount == 0){
                System.out.println("can't find supplier id. try again!");
                chekSupplierId();
            }
        }
    }
    public static void printGetItemsSupplierWise(){
        clearConsole();
        System.out.println("\n+-----------------------------------------------------------------------+");
        System.out.println("|\t\t\t     SEARCH SUPPLIER         \t\t\t|");
        System.out.println("+-----------------------------------------------------------------------+");
    }

    public static int itemCategoriesList(){
        System.out.println("\n+-------------------+----------------------+");
        System.out.println("|\t  #\t    |    CATEGORY NAME     |");
        System.out.println("+-------------------+----------------------+");

        for (int k = 0; k < itemCategoriesCount; k++){

            System.out.printf("|\t  %-10s|\t    %-15s|%n",(k+1),itemCategory[k]);
        }
        System.out.println("+-------------------+----------------------+");

        System.out.print("\nEnter the supplier number > ");
        int itemCategoryNum = input.nextInt();

        return itemCategoryNum;
    }

    public static int suppliersList(){
        System.out.println("+-------------------+-----------------------+----------------------+");
        System.out.println("|\t  #\t    |\t  SUPPLIER ID \t    |     SUPPLIER NAME    |");
        System.out.println("+-------------------+-----------------------+----------------------+");

        for (int l = 0; l < supplierCount ; l++){

            System.out.printf("|\t  %-10s|\t     %-15s|\t    %-15s|%n",(l+1),add[l][0],add[l][1]);

        }

        System.out.println("+-------------------+-----------------------+----------------------+");

        System.out.print("\nEnter the supplier number > ");
        int supplierNum = input.nextInt();

        return supplierNum;
    }

    public static int chekItem(String itemCode){

        int chek = 0;

        for (int s = 0; s < itemCount ; s++){

            if(itemCode.equals(addItem[s][0])){
                chek = 1;
            }
        }
        return chek;
    }
    public static void addItem(){

        System.out.print("\nItem Code   : ");
        String itemCode =input.next();



        int chekItem = chekItem(itemCode);

        if(chekItem == 0){
            boolean start =true;
            while (start){

                L7:	for (int w = itemCount ; w < addItem.length; w++){				// 100
                    L8:	for (int e = 0; e < addItem[w].length; e++){		// [100][6] => (0,1,2,3,4,5)

                        if(e == 0){
                            addItem[w][0] =itemCode;	//item code
                            continue L8;

                        }else if(e == 1){
                            System.out.println("\nSuppliers list:   : ");
                            int supplierNum = suppliersList();

                            addItem[w][e] = add[supplierNum-1][0];		//supplier id
                            continue L8;

                        }else if(e == 2){
                            System.out.println("Item Categories:   : ");
                            int itemCategoryNum = itemCategoriesList();

                            addItem[w][e] = itemCategory[itemCategoryNum-1];		//item category
                            continue L8;

                        }else if(e == 3){
                            System.out.print("\nDescription :");
                            addItem[w][e] =input.next();		//description :
                            continue L8;

                        }else if(e == 4){
                            System.out.print("Unit price  :");
                            addItem[w][e] =input.next();		//unit price  :
                            continue L8;

                        }else if(e == 5){
                            System.out.print("Qty on hand :");
                            addItem[w][e] =input.next();		//qty on hand :

                            itemCount++;
                        }


                    }
                    System.out.print("added successfully! Do you want to add another Item(Y/N)? ");
                    String want = input.next();

                    if(want.equals("y") || want.equals("Y")){
                        addItem();
                    }else if(want.equals("n") || want.equals("N")){
                        stockManagement();
                    }
                }

            }
        }else{
            System.out.println("already exists , try another item code ");
            addItem();
        }

    }
    public static void chekSupplier(){

        if(supplierCount == 0){
            System.out.println("\nOOPS! It seems that you don't have any suppliers in the system.");

            System.out.print("Do you want to add a new supplier?(Y/N) ");
            String choos =input.next();

            if(choos.equals("y") || choos.equals("Y")){
                addSupplier();
            }else if(choos.equals("n") || choos.equals("N")){
                stockManagement();
            }
        }else if(supplierCount > 0){
            addItem();
        }
    }
    public static void printAddItem(){
        clearConsole();
        System.out.println("\n+-----------------------------------------------------------------------+");
        System.out.println("|\t\t\t         ADD ITEM         \t\t\t|");
        System.out.println("+-----------------------------------------------------------------------+");
    }

    public static void itemCategoriesViwe(){
        System.out.println("\n+-------------------+----------------------+");
        System.out.println("|\t  #\t    |    CATEGORY NAME     |");
        System.out.println("+-------------------+----------------------+");

        for (int k = 0; k < itemCategoriesCount; k++){

            System.out.printf("|\t  %-10s|\t    %-15s|%n",(k+1),itemCategory[k]);
        }
        System.out.println("+-------------------+----------------------+");

        System.out.print("Do you want to go supplier manage page(Y/N)? ");
        String want = input.next();

        if(want.equals("y") || want.equals("Y")){
            manageItemCategory();
        }else if(want.equals("n") || want.equals("N")){
            System.exit(0);
        }

    }

    public static void updateItemCategory(){
        int equalCount = 0;

        boolean ok= true;
        W1:	while (ok){
            System.out.print("\nEnter the item category: ");
            String categoryName = input.next();


            for (int k = 0; k < itemCategoriesCount; k++){

                if(categoryName.equals(itemCategory[k])){

                    System.out.print("\nEnter the new item category: ");
                    itemCategory[k] = input.next();

                    equalCount++;
                }
            }


            if(equalCount < 1){
                System.out.println("can't find item category. try again!");
                updateItemCategory();
            }

            System.out.print("update successfully! Do you want to update another item category?(Y/N) ");
            String cho = input.next();

            if(cho.equals("y") || cho.equals("Y")){
                equalCount = 0;
            }else if(cho.equals("n") || cho.equals("N")){
                manageItemCategory();
            }

        }
    }
    public static void printUpdateItemCategory(){
        clearConsole();
        System.out.println("\n+-----------------------------------------------------------------------+");
        System.out.println("|\t\t\t   UPDATE ITEM CATEGORY       \t\t\t|");
        System.out.println("+-----------------------------------------------------------------------+");
    }

    public static void deleteItemCategory(){
        int equalCount = 0;

        boolean ok= true;
        W1:	while (ok){
            System.out.print("\nEnter the item category: ");
            String categoryName = input.next();


            for (int k = 0; k < itemCategory.length; k++){

                if(categoryName.equals(itemCategory[k])){

                    for (int i = 1; i < (itemCategoriesCount-1); i++){	//category last eliment index number =(itemCategoriesCount-1)

                        itemCategory[k] = itemCategory[k+1];
                    }

                    itemCategory[itemCategoriesCount-1] =null;

                    itemCategoriesCount--;

                    equalCount++;
                }else{
                    continue;
                }
            }


            if(equalCount < 1){
                System.out.println("can't find item category. try again!");
                deleteItemCategory();
            }

            System.out.print("deleted successfully! Do you want to delete another item category?(Y/N) ");
            String cho = input.next();

            if(cho.equals("y") || cho.equals("Y")){
                equalCount = 0;
            }else if(cho.equals("n") || cho.equals("N")){
                manageItemCategory();
            }

        }
    }
    public static void printDeleteItemCategory(){
        clearConsole();
        System.out.println("\n+-----------------------------------------------------------------------+");
        System.out.println("|\t\t\t   DELETE ITEM CATEGORY       \t\t\t|");
        System.out.println("+-----------------------------------------------------------------------+");
    }

    public static void addItemCategory(){
        for (int q = itemCategoriesCount; q < itemCategory.length; q++){

            System.out.print("\nEnter the new item category: ");
            itemCategory[itemCategoriesCount] = input.next();

            itemCategoriesCount++;

            System.out.print("added successfully! Do you want to add another category(Y/N)?");
            String choo = input.next();

            if(choo.equals("y") || choo.equals("Y")){
                continue;
            }else if(choo.equals("n") || choo.equals("N")){
                manageItemCategory();
            }
        }

    }
    public static void printAddItemCategory(){
        clearConsole();
        System.out.println("\n+-----------------------------------------------------------------------+");
        System.out.println("|\t\t\t     ADD ITEM CATEGORY         \t\t\t|");
        System.out.println("+-----------------------------------------------------------------------+");
    }

    public static void manageItemCategory(){
        clearConsole();
        System.out.println("\n+-----------------------------------------------------------------------+");
        System.out.println("|\t\t\t   MANAGE ITEM CATEGORY       \t\t\t|");
        System.out.println("+-----------------------------------------------------------------------+");

        System.out.print("\n[1] Add New Item Category");
        System.out.println("\t\t\t[2] Delete Item Category");
        System.out.print("[3] Update Item Category");
        System.out.println("\t\t\t[4] Stock Management\n");

        System.out.print("Enter an option to continue > ");
        int opti = input.nextInt();

        if(opti == 1){
            printAddItemCategory();
            addItemCategory();
        }else if(opti == 2){
            printDeleteItemCategory();
            deleteItemCategory();
        }else if(opti == 3){
            printUpdateItemCategory();
            updateItemCategory();
        }else if(opti == 4){
            stockManagement();
        }else if(opti == 5){
            itemCategoriesViwe();
        }
    }

    public static void stockManagement(){
        clearConsole();
        System.out.println("\n+-----------------------------------------------------------------------+");
        System.out.println("|\t\t\t     STOCK MANAGEMENT         \t\t\t|");
        System.out.println("+-----------------------------------------------------------------------+");

        System.out.print("\n[1] Manage Item Categories");
        System.out.println("\t\t\t[2] Add Item");
        System.out.print("[3] Get Items Supplier Wise");
        System.out.println("\t\t\t[4] View Items");
        System.out.print("[5] Rank Items Per Unit Price");
        System.out.println("\t\t\t[6] Home Page\n ");

        System.out.print("Enter an option to continue > ");
        int opt = input.nextInt();

        if(opt == 1){
            manageItemCategory();
        }else if(opt == 2){
            printAddItem();
            chekSupplier();

        }else if(opt == 3){
            printGetItemsSupplierWise();
            chekSupplierId();

        }else if(opt == 4){
            printViewItems();
            viewItems();

        }else if(opt == 5){
            printRankItemsUnitPrice();
            rankItemsUnitPrice();

        }else if(opt ==6){
            homePage();
        }
    }

    public static void searchSupplier(){
        int equalCount = 0;

        boolean ok= true;
        W1:	while (ok){
            System.out.print("\nSupplier ID : ");
            String supplierId = input.next();

            L3:	for (int l = 0; l < supplierCount; l++){

                if(supplierId.equals(add[l][0])){

                    equalCount++;

                    System.out.println("Supplier Name : "+add[l][1]);
                }
            }

            if(equalCount == 0){
                System.out.println("can't find supplier id. try again!");
                searchSupplier();
            }

            System.out.print("added successfully! Do you want to add another(Y/N)? ");
            String cho = input.next();

            if(cho.equals("y") || cho.equals("Y")){
                equalCount = 0;
            }else if(cho.equals("n") || cho.equals("N")){
                supplierManage();
            }

        }
    }
    public static void printSearchSupplier(){
        clearConsole();
        System.out.println("\n+-----------------------------------------------------------------------+");
        System.out.println("|\t\t\t       SEARCH SUPPLIER       \t\t\t|");
        System.out.println("+-----------------------------------------------------------------------+");
    }

    public static void viewSupplier(){

        System.out.println("\n+------------------------+----------------------+");
        System.out.println("|\tSUPPLIER ID \t |     SUPPLIER NAME    |");
        System.out.println("+------------------------+----------------------+");

        for (int l = 0; l < supplierCount ; l++){

            System.out.printf("|\t  %-15s|\t %-15s|%n",add[l][0],add[l][1]);

        }

        System.out.println("+------------------------+----------------------+");

        System.out.print("Do you want to go supplier manage page(Y/N)? ");
        String want = input.next();

        if(want.equals("y") || want.equals("Y")){
            supplierManage();
        }else if(want.equals("n") || want.equals("N")){
            System.exit(0);
        }

    }
    public static void printViewSupplier(){
        clearConsole();
        System.out.println("\n+-----------------------------------------------------------------------+");
        System.out.println("|\t\t\t       VIEW SUPPLIER       \t\t\t|");
        System.out.println("+-----------------------------------------------------------------------+");
    }

    public static void deleteSupplier(){
        int equalCount = 0;

        boolean ok= true;
        W1:	while (ok){
            System.out.print("\nSupplier ID : ");
            String supplierId = input.next();

            L3:	for (int l = 0; l < add.length ; l++){

                if(supplierId.equals(add[l][0])){

                    for (int a = l; a < (supplierCount-1); a++){

                        add[a][0] = add[a+1][0];
                        add[a][1] = add[a+1][1];

                    }

                    add[supplierCount - 1][0] = null;
                    add[supplierCount - 1][1] = null;

                    supplierCount--;

                    equalCount++;
                }

            }

            if(equalCount < 1){
                System.out.println("can't find supplier id. try again!");
                deleteSupplier();
            }

            System.out.print("deleted successfully! Do you want to delete another?(Y/N) ");
            String cho = input.next();

            if(cho.equals("y") || cho.equals("Y")){
                equalCount = 0;
            }else if(cho.equals("n") || cho.equals("N")){
                supplierManage();
            }
        }
    }
    public static void printDeleteSupplier(){
        clearConsole();
        System.out.println("\n+-----------------------------------------------------------------------+");
        System.out.println("|\t\t\t      DELETE SUPPLIER        \t\t\t|");
        System.out.println("+-----------------------------------------------------------------------+");
    }

    public static void updateSupplier(){
        int equalCount = 0;

        boolean ok= true;
        W1:	while (ok){
            System.out.print("\nSupplier ID : ");
            String supplierId = input.next();

            L3:	for (int l = 0; l < supplierCount ; l++){
                L4:	for (int k = 0; k < 1; k++){

                    if(supplierId.equals(add[l][k])){

                        System.out.println("Supplier Name : "+add[l][1]);
                        System.out.print("\nEnter the new supplier name: ");
                        add[l][1] = input.next();

                        equalCount++;
                    }
                }
            }

            if(equalCount < 1){
                System.out.println("can't find supplier id. try again!");
                updateSupplier();
            }

            System.out.print("update Successfully! Do you want to update another supplier?(Y/N) ");
            String cho = input.next();

            if(cho.equals("y") || cho.equals("Y")){
                equalCount = 0;
            }else if(cho.equals("n") || cho.equals("N")){
                supplierManage();
            }

        }
    }
    public static void printUpdateSupplier(){
        clearConsole();
        System.out.println("\n+-----------------------------------------------------------------------+");
        System.out.println("|\t\t\t      UPDATE SUPPLIER      \t\t\t|");
        System.out.println("+-----------------------------------------------------------------------+");
    }

    public static void addSupplier(){

        L1:	for (int i = supplierCount; i < add.length ; i++){

            System.out.print("\nSupplier ID   : ");
            add[supplierCount][0] = input.next();


            for (int l = 0; l < supplierCount ; l++){

                if(add[l][0].equals(add[supplierCount][0])){
                    System.out.println("already exists. try another supplier id!");
                    continue L1;
                }
            }
            System.out.print("Supplier Name : ");
            add[supplierCount][1] = input.next();

            supplierCount++;

            System.out.print("added successfully! Do you want to add another supplier(Y/N)?");
            String ch = input.next();

            if(ch.equals("y") || ch.equals("Y")){
                continue;
            }else if(ch.equals("n") || ch.equals("N")){
                supplierManage();
            }
        }

    }
    public static void printAddSupplier(){
        clearConsole();
        System.out.println("\n+-----------------------------------------------------------------------+");
        System.out.println("|\t\t\t       ADD SUPPLIER       \t\t\t|");
        System.out.println("+-----------------------------------------------------------------------+");
    }

    public static void supplierManage(){
        clearConsole();
        System.out.println("\n+-----------------------------------------------------------------------+");
        System.out.println("|\t\t\t       SUPPLIER MANAGE       \t\t\t|");
        System.out.println("+-----------------------------------------------------------------------+");

        System.out.print("\n[1] Add Supplier");
        System.out.println("\t\t\t[2] Update Supplier");
        System.out.print("[3] Delete Supplier");
        System.out.println("\t\t\t[4] View Suppliers");
        System.out.print("[5] Search Supplier");
        System.out.println("\t\t\t[6] Home Page\n ");

        System.out.print("Enter an option to continue > ");
        int op = input.nextInt();

        if(op == 1){
            printAddSupplier();
            addSupplier();
        }else if(op == 2){
            printUpdateSupplier();
            updateSupplier();
        }else if(op == 3){
            printDeleteSupplier();
            deleteSupplier();
        }else if(op == 4){
            printViewSupplier();
            viewSupplier();
        }else if(op == 5){
            printSearchSupplier();
            searchSupplier();
        }else if(op ==6){
            homePage();
        }
    }

    public static void credentialManage(){

        boolean yes = true;
        while (yes){
            System.out.print("\nPlease enter the user name to verify it's you: ");
            String verifyUserName = input.next();

            if (verifyUserName.equals(myUserName)){
                System.out.println("Hey "+myUserName);
                while (yes){
                    System.out.print("Enter your current password: ");
                    String verifyPassword = input.next();

                    if(verifyPassword.equals(myPassword)){
                        System.out.print("Enter your new password: ");
                        String newPassword = input.next();

                        myPassword = newPassword;

                        while(yes){
                            System.out.print("Password changed successfully! Do you want to go home page (y/n): ");
                            String choose = input.next();

                            if(choose.equals("y") || choose.equals("Y")){
                                homePage();
                            }else if (choose.equals("n") || choose.equals("N")){
                                credentialManage();
                            }else{
                                System.out.println("You can only choose \"y\" or \"n\"\n");
                            }
                        }

                        yes = false;
                    }else{
                        System.out.println("incorrect password. try again!\n");
                    }

                }

            }else{
                System.out.println("invalid user name.try again!");
            }

        }
    }
    public static void printOption1(){
        clearConsole();
        System.out.println("\n+-----------------------------------------------------------------------+");
        System.out.println("|\t\t\t    CREDENTIAL MANAGE    \t\t\t|");
        System.out.println("+-----------------------------------------------------------------------+");
    }

    public static void homePage(){

        clearConsole();

        System.out.println("\n+-----------------------------------------------------------------------+");
        System.out.println("|\t\t WELCOME TO IJSE STOCK MANAGEMENT SYSTEM \t\t|");
        System.out.println("+-----------------------------------------------------------------------+");

        System.out.print("\n[1] Change the Credentials");
        System.out.println("\t\t[2] Supplier Manage");
        System.out.print("[3] Stock Manage");
        System.out.println("\t\t\t[4] Log out");
        System.out.println("[5] Exit the system\n");

        System.out.print("Enter an option to continue > ");
        int option = input.nextInt();

        if(option == 1){
            printOption1();
            credentialManage();
        }else if(option == 2){
            supplierManage();
        }else if(option == 3){
            stockManagement();
        }else if(option == 4){
            System.out.println("\nYou have successfuiil logged out...\n");
            checkUserName();
            checkPassword();
            system();
        }else if(option == 5){
            System.out.println("\nYou have successfuliil Exit the system...!");
            System.exit(0);
        }
    }

    public static void checkPassword(){
        boolean yes =true;
        while(yes){
            System.out.print("\nPassword : ");
            String password = input.next();

            if (password.equals(myPassword)){
                yes = false;
            }else{
                System.out.println("password is incorrect. please try again!");
            }
        }

    }
    public static void checkUserName(){
        System.out.println("+-----------------------------------------------------------------------+");
        System.out.println("|\t\t\t\t LOGIN PAGE \t\t\t\t|");
        System.out.println("+-----------------------------------------------------------------------+");

        boolean yes =true;
        while(yes){
            System.out.print("\nUser Name : ");
            String userName = input.next();

            if (userName.equals(myUserName)){
                yes = false;
            }else{
                System.out.println("user name is invalid. please try again!");
            }
        }

    }

    private final static void clearConsole() {
        final String os = System.getProperty("os.name");

        try {
            if (os.equals("Linux")) {
                System.out.print("\033\143");
            } else if (os.equals("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (final Exception e) {
            //handle the exception
            System.err.println(e.getMessage());
        }
    }

    public static void system(){
        homePage();
    }
    public static void main(String args[]){
        checkUserName();
        checkPassword();
        system();

    }
}
