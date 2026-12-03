package university.serviceimpl;

import university.service.ServiceProvider;
import university.service.UniversityService;

public class DifferenceProvider implements ServiceProvider {
    public UniversityService get() {
        return new CalculateDifference();
    }
}
