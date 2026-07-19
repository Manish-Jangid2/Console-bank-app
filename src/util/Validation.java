package util;

import exceptions.ValidationException;

@FunctionalInterface
public interface Validation<T> {
    void validate(T value) throws ValidationException ;
}

/* Here T is a Placeholder -> means agar aap koi value pass kar rahe ho aur sure nahi ko ki kaunsi type ki value aapko pass karni hai toh app ek placeholder ka use kar sakte ho jo har type ki value ko lega

condition bas ye hai jaha par aap is interface ka use karke method define karenge waha par aapko type pass karna padega like String , Double etc..
*  */


