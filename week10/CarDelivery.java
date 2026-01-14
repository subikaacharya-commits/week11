package week10;


class CarDelivery extends DeliveryPartner {

    public CarDelivery(int partnerId, String name, double basePay) {
        super(partnerId, name, basePay);
    }
    
    @Override
    public double calculatePayment() {
        return super.calculatePayment() + 500; //delivery charge add gareko
    }
    // Overloaded method
    public double calculatePayment(int extraOrders) {
        return calculatePayment() + (extraOrders * 100);
    }
}