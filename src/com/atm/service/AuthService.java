package com.atm.service;

import com.atm.model.Account;
import java.util.HashMap;
import java.util.Map;

public class AuthService {
    private final Map<String, Account> accounts = new HashMap<>();
    private Account loggedInAccount = null;
    private static final int MAX_ATTEMPTS = 3;

    public AuthService() {
        accounts.put("100001", new Account("100001", "Alice Johnson",    "1001", 5000.00));
        accounts.put("100002", new Account("100002", "Bob Smith",        "1002", 12000.00));
        accounts.put("100003", new Account("100003", "Carol White",      "1003", 800.00));
        accounts.put("100004", new Account("100004", "David Lee",        "1004", 3200.00));
        accounts.put("100005", new Account("100005", "Emma Davis",       "1005", 7500.00));
        accounts.put("100006", new Account("100006", "Frank Wilson",     "1006", 4300.00));
        accounts.put("100007", new Account("100007", "Grace Moore",      "1007", 9800.00));
        accounts.put("100008", new Account("100008", "Henry Taylor",     "1008", 1500.00));
        accounts.put("100009", new Account("100009", "Isabella Anderson","1009", 6700.00));
        accounts.put("100010", new Account("100010", "James Thomas",     "1010", 2300.00));
        accounts.put("100011", new Account("100011", "Karen Jackson",    "1011", 11000.00));
        accounts.put("100012", new Account("100012", "Liam Harris",      "1012", 450.00));
        accounts.put("100013", new Account("100013", "Mia Martin",       "1013", 8900.00));
        accounts.put("100014", new Account("100014", "Noah Garcia",      "1014", 3100.00));
        accounts.put("100015", new Account("100015", "Olivia Martinez",  "1015", 5600.00));
        accounts.put("100016", new Account("100016", "Paul Robinson",    "1016", 7200.00));
        accounts.put("100017", new Account("100017", "Quinn Clark",      "1017", 1900.00));
        accounts.put("100018", new Account("100018", "Rachel Rodriguez", "1018", 4100.00));
        accounts.put("100019", new Account("100019", "Samuel Lewis",     "1019", 6300.00));
        accounts.put("100020", new Account("100020", "Tina Lee",         "1020", 2800.00));
        accounts.put("100021", new Account("100021", "Uma Walker",       "1021", 9200.00));
        accounts.put("100022", new Account("100022", "Victor Hall",      "1022", 3700.00));
        accounts.put("100023", new Account("100023", "Wendy Allen",      "1023", 5100.00));
        accounts.put("100024", new Account("100024", "Xander Young",     "1024", 8400.00));
        accounts.put("100025", new Account("100025", "Yara Hernandez",   "1025", 1200.00));
        accounts.put("100026", new Account("100026", "Zane King",        "1026", 6800.00));
        accounts.put("100027", new Account("100027", "Amber Wright",     "1027", 4500.00));
        accounts.put("100028", new Account("100028", "Brian Scott",      "1028", 7900.00));
        accounts.put("100029", new Account("100029", "Chloe Green",      "1029", 2100.00));
        accounts.put("100030", new Account("100030", "Derek Adams",      "1030", 5400.00));
        accounts.put("100031", new Account("100031", "Elena Baker",      "1031", 3900.00));
        accounts.put("100032", new Account("100032", "Felix Gonzalez",   "1032", 10500.00));
        accounts.put("100033", new Account("100033", "Gina Nelson",      "1033", 1700.00));
        accounts.put("100034", new Account("100034", "Hank Carter",      "1034", 6100.00));
        accounts.put("100035", new Account("100035", "Iris Mitchell",    "1035", 4800.00));
        accounts.put("100036", new Account("100036", "Jake Perez",       "1036", 8200.00));
        accounts.put("100037", new Account("100037", "Julia Roberts",    "1037", 2600.00));
        accounts.put("100038", new Account("100038", "Kevin Turner",     "1038", 5900.00));
        accounts.put("100039", new Account("100039", "Laura Phillips",   "1039", 3400.00));
        accounts.put("100040", new Account("100040", "Mike Campbell",    "1040", 7100.00));
        accounts.put("100041", new Account("100041", "Nina Parker",      "1041", 1100.00));
        accounts.put("100042", new Account("100042", "Oscar Evans",      "1042", 9500.00));
        accounts.put("100043", new Account("100043", "Penny Edwards",    "1043", 4200.00));
        accounts.put("100044", new Account("100044", "Randy Collins",    "1044", 6600.00));
        accounts.put("100045", new Account("100045", "Sara Stewart",     "1045", 2400.00));
        accounts.put("100046", new Account("100046", "Tom Sanchez",      "1046", 8700.00));
        accounts.put("100047", new Account("100047", "Ursula Morris",    "1047", 3600.00));
        accounts.put("100048", new Account("100048", "Vincent Rogers",   "1048", 5200.00));
        accounts.put("100049", new Account("100049", "Wanda Reed",       "1049", 7800.00));
        accounts.put("100050", new Account("100050", "Xavier Cook",      "1050", 1300.00));
        accounts.put("100051", new Account("100051", "Yasmine Morgan",   "1051", 6400.00));
        accounts.put("100052", new Account("100052", "Zack Bell",        "1052", 4700.00));
        accounts.put("100053", new Account("100053", "Amy Murphy",       "1053", 9100.00));
        accounts.put("100054", new Account("100054", "Ben Bailey",       "1054", 2900.00));
        accounts.put("100055", new Account("100055", "Cindy Rivera",     "1055", 5700.00));
        accounts.put("100056", new Account("100056", "Dan Cooper",       "1056", 3300.00));
        accounts.put("100057", new Account("100057", "Eva Richardson",   "1057", 8000.00));
        accounts.put("100058", new Account("100058", "Fred Cox",         "1058", 1800.00));
        accounts.put("100059", new Account("100059", "Gloria Howard",    "1059", 6200.00));
        accounts.put("100060", new Account("100060", "Harry Ward",       "1060", 4400.00));
        accounts.put("100061", new Account("100061", "Irene Torres",     "1061", 7600.00));
        accounts.put("100062", new Account("100062", "Jerry Peterson",   "1062", 2200.00));
        accounts.put("100063", new Account("100063", "Kate Gray",        "1063", 5500.00));
        accounts.put("100064", new Account("100064", "Leo Ramirez",      "1064", 9700.00));
        accounts.put("100065", new Account("100065", "Molly James",      "1065", 1600.00));
        accounts.put("100066", new Account("100066", "Ned Watson",       "1066", 6900.00));
        accounts.put("100067", new Account("100067", "Opal Brooks",      "1067", 4000.00));
        accounts.put("100068", new Account("100068", "Pete Kelly",       "1068", 8300.00));
        accounts.put("100069", new Account("100069", "Queen Sanders",    "1069", 2700.00));
        accounts.put("100070", new Account("100070", "Roy Price",        "1070", 5800.00));
        accounts.put("100071", new Account("100071", "Sue Bennett",      "1071", 3500.00));
        accounts.put("100072", new Account("100072", "Ted Wood",         "1072", 7300.00));
        accounts.put("100073", new Account("100073", "Una Barnes",       "1073", 1400.00));
        accounts.put("100074", new Account("100074", "Val Ross",         "1074", 6500.00));
        accounts.put("100075", new Account("100075", "Walt Henderson",   "1075", 4600.00));
        accounts.put("100076", new Account("100076", "Xena Coleman",     "1076", 9300.00));
        accounts.put("100077", new Account("100077", "Yolanda Jenkins",  "1077", 2500.00));
        accounts.put("100078", new Account("100078", "Zara Perry",       "1078", 5300.00));
        accounts.put("100079", new Account("100079", "Aaron Powell",     "1079", 8600.00));
        accounts.put("100080", new Account("100080", "Beth Long",        "1080", 3800.00));
        accounts.put("100081", new Account("100081", "Carl Patterson",   "1081", 7000.00));
        accounts.put("100082", new Account("100082", "Diana Hughes",     "1082", 1000.00));
        accounts.put("100083", new Account("100083", "Evan Flores",      "1083", 6300.00));
        accounts.put("100084", new Account("100084", "Faye Washington",  "1084", 4900.00));
        accounts.put("100085", new Account("100085", "Glen Butler",      "1085", 8100.00));
        accounts.put("100086", new Account("100086", "Hana Simmons",     "1086", 2000.00));
        accounts.put("100087", new Account("100087", "Ivan Foster",      "1087", 5600.00));
        accounts.put("100088", new Account("100088", "Jade Gonzales",    "1088", 3200.00));
        accounts.put("100089", new Account("100089", "Kirk Bryant",      "1089", 7700.00));
        accounts.put("100090", new Account("100090", "Luna Alexander",   "1090", 1900.00));
        accounts.put("100091", new Account("100091", "Marc Russell",     "1091", 6100.00));
        accounts.put("100092", new Account("100092", "Nora Griffin",     "1092", 4300.00));
        accounts.put("100093", new Account("100093", "Otto Diaz",        "1093", 9000.00));
        accounts.put("100094", new Account("100094", "Pam Hayes",        "1094", 2700.00));
        accounts.put("100095", new Account("100095", "Quincy Myers",     "1095", 5400.00));
        accounts.put("100096", new Account("100096", "Rosa Ford",        "1096", 3600.00));
        accounts.put("100097", new Account("100097", "Stan Hamilton",    "1097", 8500.00));
        accounts.put("100098", new Account("100098", "Tara Graham",      "1098", 1500.00));
        accounts.put("100099", new Account("100099", "Ulric Sullivan",   "1099", 6700.00));
        accounts.put("100100", new Account("100100", "Vera Wallace",     "1100", 4100.00));
    }

    public Account login(String accountNumber, String pin) {
        Account account = accounts.get(accountNumber);
        if (account != null && account.validatePin(pin)) {
            loggedInAccount = account;
            return account;
        }
        return null;
    }

    public void logout() { loggedInAccount = null; }

    public Account getLoggedInAccount() { return loggedInAccount; }

    public int getMaxAttempts() { return MAX_ATTEMPTS; }
}
