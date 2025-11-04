package model;

import java.util.Date;

import enums.ContractType;
import enums.Role;
import enums.Status;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "contract")
public class Contract {

	 @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(name = "user_id", unique = true, nullable = false)
	    private Long userId;

	    @Column(name ="file_name", nullable = false)
	    private String fileName;

	    @Column(name = "upload_date", nullable=false)
	    private Date uploadDate;
	    
	    @Enumerated(EnumType.STRING)
	    @Column(name="status", nullable=false)
	    private Status status= Status.CARICATO;
	    
	    @Column(name= "total_amount")
	    private double totalAmount;
	    
	    @Column(name = "start_date", nullable=false)
	    private Date startDate;
	    
	    @Column(name = "end_date", nullable=false)
	    private Date endDate;
	    
	    @Enumerated(EnumType.STRING)
	    @Column(name = "contract_type", nullable=false)
	    private ContractType contractType;

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public Long getUserId() {
			return userId;
		}

		public void setUserId(Long userId) {
			this.userId = userId;
		}

		public String getFileName() {
			return fileName;
		}

		public void setFileName(String fileName) {
			this.fileName = fileName;
		}

		public Date getUploadDate() {
			return uploadDate;
		}

		public void setUploadDate(Date uploadDate) {
			this.uploadDate = uploadDate;
		}

		public Status getStatus() {
			return status;
		}

		public void setStatus(Status status) {
			this.status = status;
		}

		public double getTotalAmount() {
			return totalAmount;
		}

		public void setTotalAmount(double totalAmount) {
			this.totalAmount = totalAmount;
		}

		public Date getStartDate() {
			return startDate;
		}

		public void setStartDate(Date startDate) {
			this.startDate = startDate;
		}

		public Date getEndDate() {
			return endDate;
		}

		public void setEndDate(Date endDate) {
			this.endDate = endDate;
		}

		public ContractType getContractType() {
			return contractType;
		}

		public void setContractType(ContractType contractType) {
			this.contractType = contractType;
		}
	    
	    
}
