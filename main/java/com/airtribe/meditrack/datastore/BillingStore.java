package main.java.com.airtribe.meditrack.datastore;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import main.java.com.airtribe.meditrack.entity.Bill;

public class BillingStore extends DataStore<Bill>{

    private final Map<String, Bill> billMap =
            new HashMap<>();

    @Override
    public void add(Bill bill) {

        super.add(bill);

        billMap.put(bill.getId(), bill);
    }

    @Override
    public void remove(Bill bill) {

        super.remove(bill);

        billMap.remove(bill.getId());
    }

    public Bill findById(String id) {

        return billMap.get(id);
    }

    @Override
    public List<Bill> getAll() {

        return super.getAll();
    }
    
}
