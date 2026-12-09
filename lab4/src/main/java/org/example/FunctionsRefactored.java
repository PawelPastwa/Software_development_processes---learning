package com.example;

import java.util.Date;
import java.util.List;

public class FunctionsRefactored {

    // 1. Jedna rzecz na raz (Oddelegowanie do dedykowanego serwisu)

    /* ORYGINAŁ:
    public void saveProduct(String productName, double price) {
        productReposiroty.save(productName);
        priceRepository.save(price);
        shopRepository.newPurchase(productName, price);
        userRepository.updateUserPurchase(getCurrentUser(), productName, price);
    }
    */

    public void saveProduct(String productName, double price) {
        productFascade.registerNewProduct(productName, price, getCurrentUser());
    }

    // 2. Jeden poziom abstrakcji (Kontroler zajmuje się tylko ruchem HTTP)

    /* ORYGINAŁ:
    @PostMapping("/api/document")
    public User saveDocument(@RequestBody Document doc) {
        doc.setCreationDate(new Date());
        doc.setCreator(sessionGetUserId());
        return documentRepository.save(doc);
    }
    */

    @PostMapping("/api/document")
    public User saveDocument(@RequestBody Document doc) {
        return documentService.createAndSaveDocument(doc);
    }

    // 3. Czytanie z góry na dół (Zmienne blisko użycia, usunięcie zbędnych zapytań)

    /* ORYGINAŁ:
    public void updateProduct(long idProduct, String productName) {
        productReposiroty.save(product);
        for(int i=0; i<products.size(); i++) {
            System.out.println(products.get(i));
        }
        productRepository.setName(productName);
        productReposiroty.find(product);
        List<Product> products = productRepository.findAll();
        Product product=null;
        return products;
    }
    */

    public List<Product> updateProduct(long idProduct, String productName) {
        Product product = productRepository.findById(idProduct);
        product.setName(productName);
        productRepository.save(product);

        List<Product> products = productRepository.findAll();
        for (int i = 0; i < products.size(); i++) {
            System.out.println(products.get(i));
        }
        return products;
    }

    // 4. Redukcja argumentów poprzez obiekt kontekstowy (Parameter Object)

    /* ORYGINAŁ:
    public void modifyAllParametersOfSummerTripPlan(TripPlan trip, List<Member> members, Accomodation[] sleepPlaces, List<Ticket> tickets, Date startTripDate, Date[] tripMiddleDates, Date endTripDate, List<Item> itemsToTake, Contact[] contacts, Weather weatherInformations, List<MedicalInformation> medInfos) {
        tripRepository.save(trip);
        eMailService.send(trip, members, tickets, itemsToTake, medInfos, weatherInformations);
    }
    */

    public void modifySummerTripPlan(TripContext context) {
        tripRepository.save(context.getTripPlan());
        eMailService.sendTripDetails(context);
    }

    // 5. Brak skutków ubocznych (Metoda robi tylko to, co mówi jej nazwa)

    /* ORYGINAŁ:
    public int saveGameResult(Player player, Result result) {
        player.sendMessage(result);
        if(player.getCountry()=="Poland" && result.getScore()>1000) {
            player.setWinCount(player.getWinCount()+1);
            serverConnection.renew();
        }
        return gameRepository.save(player, result);
    }
    */

    public int saveGameResult(Player player, Result result) {
        return gameRepository.save(player, result);
    }

    // 6. Unikanie duplikatów (Wyodrębnienie wspólnej logiki)

    /* ORYGINAŁ:
    public boolean checkUser(long userId, Token token) {
        User user = userRepository.findById(userId);
        boolean isVerifiedUser = userRepository.verifyUser(user, token);
        return isVerifiedUser;
    }
    public User updateUser(long userId, Token token, String userName, String userTelNumber) {
        User user = userRepository.findById(userId);
        boolean isVerifiedUser = userRepository.verifyUser(user, token);
        if(isVerifiedUser) {
            user.setTel(userTelNumber);
            return userRepository.save(user);
        } else return null;
    }
    */

    private User getVerifiedUser(long userId, Token token) {
        User user = userRepository.findById(userId);
        if (user != null && userRepository.verifyUser(user, token)) {
            return user;
        }
        return null;
    }

    public boolean checkUser(long userId, Token token) {
        return getVerifiedUser(userId, token) != null;
    }

    public User updateUser(long userId, Token token, String userTelNumber) {
        User user = getVerifiedUser(userId, token);
        if (user != null) {
            user.setTel(userTelNumber);
            return userRepository.save(user);
        }
        throw new SecurityException("User not verified or does not exist");
    }

    // 7. Unikanie nawigacji przechodniej (Prawo Demeter)

    /* ORYGINAŁ:
    List<Privilege> privileges = getCountry(idCountry).getCompany(idCompany).getDepartment(idDepartment).getEmploee(idDepartmentEmployee).gerPermissions();
    */

    public List<Privilege> getEmployeePrivileges(long employeeId) {
        return employeeService.getPermissions(employeeId);
    }
}