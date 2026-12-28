import java.util.List;

public class UpdateRestaurant {

    private final FileRepository repo = new FileRepository();

    public boolean exists(int id) {
        List<Restaurant> restaurants = repo.load();

        for (Restaurant r : restaurants) {
            if (r.getRestaurantId() == id) {
                return true;
            }
        }

        return false;
    }

    public void update(int id, String name, String location,
                       String cuisine, String hours, String phone) {

        List<Restaurant> restaurants = repo.load();

        for (Restaurant r : restaurants) {
            if (r.getRestaurantId() == id) {

                r.setName(name);
                r.setLocation(location);
                r.setCuisine(cuisine);
                r.setOpeningHours(hours);
                r.setPhone(phone);

                repo.save(restaurants);

                System.out.println("Restaurant updated successfully.");
                return;
            }
        }

        System.out.println("Restaurant ID does not exist.");
    }
}