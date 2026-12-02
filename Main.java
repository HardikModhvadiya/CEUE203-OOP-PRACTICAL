package club.app;

import club.model.BasicMembership;
import club.model.Freezable;
import club.model.FreezeLimitException;
import club.model.InvalidDurationException;
import club.model.Membership;
import club.model.PremiumMembership;

public class Main {
    public static void main(String[] args) {
        Membership[] memberships = new Membership[4];
        memberships[0] = new BasicMembership("Asha", 3);
        memberships[1] = new BasicMembership("Ravi");
        memberships[2] = new PremiumMembership("Meera", 6);
        memberships[3] = new PremiumMembership("Karan", 12);

        for (Membership membership : memberships) {
            System.out.println("Created: " + membership.receipt());
        }

        try {
            new BasicMembership("Tina", 0);
        } catch (InvalidDurationException exception) {
            System.out.println("Rejected: " + exception.getMessage());
        }

        int[] freezeMemberIndexes = {2, 2, 3, 0};
        int[] freezeDays = {20, 15, 30, 10};
        for (int i = 0; i < freezeDays.length; i++) {
            Membership membership = memberships[freezeMemberIndexes[i]];
            int days = freezeDays[i];
            if (membership instanceof Freezable) {
                try {
                    ((Freezable) membership).freeze(days);
                    System.out.println(membership.getName() + ": frozen "
                            + days + " day(s)");
                } catch (FreezeLimitException exception) {
                    System.out.println(membership.getName() + ": "
                            + exception.getMessage());
                }
            } else {
                System.out.println(membership.getName()
                        + ": freezing not available for " + membership.type());
            }
        }

        double totalFees = 0;
        for (Membership membership : memberships) {
            totalFees += membership.totalFee();
        }
        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.printf("Total fees: Rs. %.2f%n", totalFees);
    }
}
