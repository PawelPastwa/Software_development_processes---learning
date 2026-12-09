package com.example;
public class ErrorHandlingRefactored {

    // 1. Używanie wyjątków zamiast kodów błędu

    /* ORYGINAŁ:
    public Object createTicket(Ticket ticket) {
        if(loadTicket(ticket.getId()) instanceof Ticket) {
            return TICKET_ALREADY_EXISTS;
        }else{
            ticket = saveTicket(ticket);
            if(ticket==null)
                return TICKET_PERSIST_ERROR;
        }
        return TICKET_PERSISTED;
    }
    */

    public Ticket createTicket(Ticket ticket) {
        if (loadTicket(ticket.getId()) != null) {
            throw new DuplicateTicketException("Ticket already exists for ID: " + ticket.getId());
        }

        Ticket savedTicket = saveTicket(ticket);
        if (savedTicket == null) {
            throw new PersistenceException("Failed to persist the ticket");
        }
        return savedTicket;
    }

    // 2. Instrukcje Try-Catch-Finally dla bezpiecznego zamykania zasobów

    /* ORYGINAŁ:
    public void processMovie(Movie movie) {
        //this method may throw ProcessException and probably not known exceptions
        movieProcessor.process(movie);
        //this method should be invoked whether the exception occurs or not
        movieProcessor.close();
    }
    */

    public void processMovie(Movie movie) {
        try {
            movieProcessor.process(movie);
        } finally {
            movieProcessor.close();
        }
    }

    // 3. Kontekst w zgłaszanym wyjątku

    /* ORYGINAŁ:
    public void validatePaymentCard(String cardNumber) {
        if(!cardRepository.verifyExpirationDate(cardNumber)) {
            throw new ValidationException("Payment card expired");
        }
    }
    */

    public void validatePaymentCard(String cardNumber) {
        if (!cardRepository.verifyExpirationDate(cardNumber)) {
            throw new ValidationException("Payment card expired. Card ending in: " +
                    cardNumber.substring(cardNumber.length() - 4));
        }
    }

    // 4. Eliminacja zwracania i przyjmowania null

    /* ORYGINAŁ:
    public Invoice createInvoice(Invoice invoice) {
        if(invoiceRepository.findById(invoice.getId())!=null) {
            return null;
        }
        return invoiceRepository.save(invoice);
    }
    public Invoice editInvoice(int invoiceId, Invoice invoice) {
        Invoice invoice = invoiceRepository.findById(invoiceId);
        if(invoice!=null){
            this.invoice = invoice;
            invoiceRepository.save(invoice);
        }else{
            invoiceRepository.register(invoiceId, null);
        }
        return invoice;
    }
    */

    public Invoice createInvoice(Invoice invoice) {
        if (invoiceRepository.findById(invoice.getId()).isPresent()) {
            throw new DuplicateInvoiceException("Invoice already exists with ID: " + invoice.getId());
        }
        return invoiceRepository.save(invoice);
    }

    public Invoice editInvoice(int invoiceId, Invoice updatedInvoice) {
        Invoice existingInvoice = invoiceRepository.findById(invoiceId)
                .orElseThrow(() -> new EntityNotFoundException("Invoice not found for ID: " + invoiceId));

        existingInvoice.updateData(updatedInvoice);
        return invoiceRepository.save(existingInvoice);
    }
}