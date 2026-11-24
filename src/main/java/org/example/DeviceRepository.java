
package org.example;

import java.util.List;

public interface DeviceRepository {

    void save(device device);

    List<device> findAll();

    device findById(String id);

}
