package ticketbooking.services;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import ticketbooking.Util.UserServiceUtil;
import ticketbooking.entities.Ticket;
import ticketbooking.entities.Train;
import ticketbooking.entities.User;

public class UserBookingService {
    // This service will handle user booking related operations
    // such as booking a ticket, canceling a ticket, etc.
    private User user;
    private List<User> userList; // list of all users to read and write to json file
    private static final String USERS_FILE_PATH = "src/main/java/ticketbooking/localDb/users.json";

    // mapper to convert user object to json and vice versa
    private ObjectMapper objectMapper = new ObjectMapper()
            .setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE)
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    public UserBookingService(User user) throws IOException {
        this.user = user;
        loadUsers();
    }
    public List<User> loadUsers() throws IOException {
        File usersFile = new File(USERS_FILE_PATH);
        userList = objectMapper.readValue(usersFile, new TypeReference<List<User>>() {
        });
        return userList;
    }

    public UserBookingService() throws IOException {
        loadUsers();
    }

    public Boolean signUpUser(User user) {
        try {
            userList.add(user); // add new user to list
            objectMapper.writeValue(new File(USERS_FILE_PATH), userList); // write updated list back to file
        } catch (IOException e) {
            e.printStackTrace();
            return Boolean.FALSE; // failed to write to file
        }
        return Boolean.TRUE; // user signed up successfully
    }

    public LoginResult loginUser(User user) {
        Optional<User> byName = userList.stream()
                .filter(u -> u.getName().equals(user.getName()))
                .findFirst();
        if (byName.isEmpty()) {
            return LoginResult.USER_NOT_FOUND;
        }
        User storedUser = byName.get();
        if (storedUser.getHashedPassword() == null
                || !UserServiceUtil.checkPassword(user.getPassword(), storedUser.getHashedPassword())) {
            return LoginResult.WRONG_PASSWORD;
        }
        this.user = storedUser;
        return LoginResult.SUCCESS;
    }

    public Boolean logOut() {
        this.user = null;
        return Boolean.TRUE;
    }

    public void fetchBooking() {
        user.printTicketsBooked();
    }

    public Boolean cancelBooking(String ticketId) {
        List<Ticket> tickets = user.getTicketsBooked();
        Optional<Ticket> ticketToCancel = tickets.stream()
                .filter(t -> t.getTicketId().equals(ticketId))
                .findFirst();
        if (ticketToCancel.isPresent()) {
            // remove ticket from current user
            tickets.remove(ticketToCancel.get());
            // update same user in userList
            for (int i = 0; i < userList.size(); i++) {
                if (userList.get(i).getName().equals(user.getName())) {
                    userList.set(i, user);
                    break;
                }
            }
            try {
                // write updated list to json
                objectMapper.writeValue(new File(USERS_FILE_PATH),userList);
            } catch (IOException e) {
                e.printStackTrace();
                return Boolean.FALSE;
            }
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public List<Train> searchTrains(String source, String destination) {
        try{
            TrainService trainService = new TrainService();
            return trainService.searchTrains(source, destination);
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return null;
    }
}