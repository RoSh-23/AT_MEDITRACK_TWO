package main.java.com.airtribe.meditrack.util;

import java.util.EnumMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import main.java.com.airtribe.meditrack.Enums.IdType;

public class IdGenerator {

    private static IdGenerator instance;
    private Map<IdType, AtomicLong> countersMap;

    private IdGenerator() {
        countersMap = new EnumMap<>(IdType.class);

        countersMap.put(IdType.PERSON, new AtomicLong(100));
        countersMap.put(IdType.APPOINTMENT, new AtomicLong(100));
        countersMap.put(IdType.BILL, new AtomicLong(100));
        
    }

    public static IdGenerator getInstance() {
        if(instance == null) {
            instance = new IdGenerator();
        }

        return instance;
    }

    public String getNextId(IdType idType) {
        AtomicLong counter = this.countersMap.get(idType);
        Long nextId = counter.incrementAndGet();

        return switch(idType) {
            case IdType.PERSON -> "PER-" + nextId;
            case IdType.APPOINTMENT -> "APT-" + nextId;
            case IdType.BILL -> "BILL-" + nextId;
        };
    }
}
