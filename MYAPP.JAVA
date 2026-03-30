import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

class Photo {
    String imagePath;

    Photo(String imagePath) {
        this.imagePath = imagePath;
    }
}

class User {
    String username;
    List<Photo> photos;

    User(String username) {
        this.username = username;
        this.photos = new ArrayList<>();
    }

    void addPhoto(Photo photo) {
        photos.add(photo);
    }

    Photo sharePhoto() {
        if (photos.isEmpty()) {
            return null;
        }
        Random rand = new Random();
        return photos.get(rand.nextInt(photos.size()));
    }
}

class PhotoExchangeApp {
    List<User> users;

    PhotoExchangeApp() {
        users = new ArrayList<>();
    }

    void registerUser(String username) {
        users.add(new User(username));
    }

    void exchangePhotos(User user) {
        for (User otherUser : users) {
            if (!otherUser.username.equals(user.username)) {
                Photo sharedPhoto = otherUser.sharePhoto();
                if (sharedPhoto != null) {
                    System.out.println(user.username + " received a photo from " + otherUser.username + ": " + sharedPhoto.imagePath);
                }
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        PhotoExchangeApp app = new PhotoExchangeApp();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your username:");
        String username = scanner.nextLine();
        app.registerUser(username);

        while (true) {
            System.out.println("Enter photo path to upload or type 'exit' to quit:");
            String input = scanner.nextLine();
            if (input.equals("exit")) {
                break;
            }
            app.users.get(0).addPhoto(new Photo(input));
            app.exchangePhotos(app.users.get(0));
        }
        scanner.close();
    }
}
