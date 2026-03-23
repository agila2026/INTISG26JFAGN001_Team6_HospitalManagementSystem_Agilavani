package com.cognizant.service;

import com.cognizant.model.Billing;
import com.cognizant.dao.BillingDAO;
import com.cognizant.exception.DatabaseException;
import java.util.List;

public class BillingService {
    private BillingDAO billingDAO = new BillingDAO();

    public void generateBill(Billing billing) throws DatabaseException {
        billingDAO.addBilling(billing);
    }

    public Billing getBillingDetails(int billingId) throws DatabaseException {
        return billingDAO.getBillingById(billingId);
    }

    public List<Billing> getAllBillings() throws DatabaseException {
        return billingDAO.getAllBillings();
    }

    public List<Billing> getPatientBillings(int patientId) throws DatabaseException {
        return billingDAO.getBillingsByPatientId(patientId);
    }

    public void updateBillingStatus(Billing billing) throws DatabaseException {
        billingDAO.updateBilling(billing);
    }

    public void removeBilling(int billingId) throws DatabaseException {
        billingDAO.deleteBilling(billingId);
    }
}
