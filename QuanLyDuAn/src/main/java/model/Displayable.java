package model;

import java.io.Serializable;

/**
 * Interface chung để các model có thể đưa dữ liệu ra JTable dễ dàng.
 */
public interface Displayable extends Serializable {
    Object[] toObject();
}
