package net.nco.sklad.dto;

import java.math.BigDecimal;
import java.sql.Time;
import java.sql.Timestamp;
import java.time.format.DateTimeFormatter;

public class CardFullDTO {
    private Long idCard;
    private Long cardNumber;
    private String denominationName;
    private String nomenclatureName;
    private Timestamp createdAt;
    private String createdAtFormatted;
    private Timestamp closedAt;
    private int category;
    private String cardStatus;
    private Double qtyPS;
    private Double qtyBTS;
    private Double qtyDepartment;
    private BigDecimal price;
    private Double totalQuantity;
    private BigDecimal totalSum;

    // , Double totalQuantity, BigDecimal totalSum)
    public CardFullDTO(Long idCard, Long cardNumber, String denominationName, String nomenclatureName, Timestamp createdAt, Timestamp closedAt, int category, String cardStatus, Double qtyPS, Double qtyBTS, Double qtyDepartment, BigDecimal price) {
        this.idCard = idCard;
        this.cardNumber = cardNumber;
        this.denominationName = denominationName;
        this.nomenclatureName = nomenclatureName;
        this.createdAt = createdAt;
        this.closedAt = closedAt;
        this.category = category;
        this.cardStatus = cardStatus;
        this.qtyPS = qtyPS;
        this.qtyBTS = qtyBTS;
        this.qtyDepartment = qtyDepartment;
        this.price = price;
        //this.totalQuantity = totalQuantity;
        //this.totalSum = totalSum;
    }

    public Long getIdCard() {
        return idCard;
    }

    public void setIdCard(Long idCard) {
        this.idCard = idCard;
    }

    public Long getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(Long cardNumber) {
        this.cardNumber = cardNumber;
    }

    public String getDenominationName() {
        return denominationName;
    }

    public void setDenominationName(String denominationName) {
        this.denominationName = denominationName;
    }

    public String getNomenclatureName() {
        return nomenclatureName;
    }

    public void setNomenclatureName(String nomenclatureName) {
        this.nomenclatureName = nomenclatureName;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public Timestamp getClosedAt() {
        return closedAt;
    }

    public void setClosedAt(Timestamp closedAt) {
        this.closedAt = closedAt;
    }

    public int getCategory() {
        return category;
    }

    public void setCategory(int category) {
        this.category = category;
    }

    public String getCardStatus() {
        return cardStatus;
    }

    public void setCardStatus(String cardStatus) {
        this.cardStatus = cardStatus;
    }

    public Double getQtyPS() {
        return qtyPS;
    }

    public void setQtyPS(Double qtyPS) {
        this.qtyPS = qtyPS;
    }

    public Double getQtyBTS() {
        return qtyBTS;
    }

    public void setQtyBTS(Double qtyBTS) {
        this.qtyBTS = qtyBTS;
    }

    public Double getQtyDepartment() {
        return qtyDepartment;
    }

    public void setQtyDepartment(Double qtyDepartment) {
        this.qtyDepartment = qtyDepartment;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Double getTotalQuantity() {
        return totalQuantity;
    }

    public void setTotalQuantity(Double totalQuantity) {
        this.totalQuantity = totalQuantity;
    }

    public BigDecimal getTotalSum() {
        return totalSum;
    }

    public void setTotalSum(BigDecimal totalSum) {
        this.totalSum = totalSum;
    }

    public String getCreatedAtFormatted() {
        return this.createdAtFormatted;
    }

    public void setCreatedAtFormatted(Timestamp createdAt) {
        this.createdAtFormatted = createdAt.toLocalDateTime().format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm"));
    }
}//end class
