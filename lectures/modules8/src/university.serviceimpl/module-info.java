module university.serviceimpl {
    requires university.service;
    provides university.service.ServiceProvider
            with university.serviceimpl.AverageProvider, university.serviceimpl.DifferenceProvider;
}
