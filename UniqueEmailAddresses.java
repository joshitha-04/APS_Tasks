
import java.util.*;

class UniqueEmailAddresses {
    public static int numUniqueEmails(String[] emails) {
        Set<String> set = new HashSet<>();

        for (String email : emails) {
            String[] parts = email.split("@");
            String local = parts[0];
            String domain = parts[1];

            // remove everything after '+'
            if (local.contains("+")) {
                local = local.substring(0, local.indexOf('+'));
            }

            // remove dots
            local = local.replace(".", "");

            set.add(local + "@" + domain);
        }
        return set.size();
    }

    public static void main(String[] args) {
        String[] emails = {
            "test.email+alex@leetcode.com",
            "test.e.mail+bob@leetcode.com",
            "testemail+david@leetcode.com"
        };

        System.out.println(numUniqueEmails(emails)); // Output: 1
    }
}
