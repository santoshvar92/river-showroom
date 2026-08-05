import { useEffect, useState } from "react";
import "./Lead.css";
import { LeadDetail } from "../../api/lead/lead";
import { registerLead } from "../../api/lead/leadApi";
import { getExecutiveSalesUsers } from "../../api/user/userApi";
import { UserRecord } from "../../api/user/user";

const Lead = () => {
  const [executives, setExecutiveSalesUsers] = useState<UserRecord[]>([]);
  const [executiveDisabled, setExecutiveDisabled] = useState(false);

  useEffect(() => {
    const load = async () => {
      try {
        const executives = await getExecutiveSalesUsers();
        setExecutiveSalesUsers(executives);
      } catch (e: any) {
        if (e.status === 403) {
          const username = localStorage.getItem("username") ?? "";

          setExecutiveDisabled(true);

          setFormData((prev) => ({
            ...prev,
            executiveName: username,
          }));
        } else {
          alert("Unable to load page");
        }
      }
    };

    load();
  }, []);

  const [formData, setFormData] = useState<LeadDetail>({
    bookingStatus: "",
    curDate: new Date(),
    customerEmailId: "",
    customerName: "",
    customerPhoneNumber: "",
    customerStatus: "",
    invoice: "",
    source: "",
    testDriveStatus: "",
    executiveName: "",
  });

  const handleChange = (
    e: React.ChangeEvent<HTMLInputElement | HTMLSelectElement>,
  ) => {
    const { name, value } = e.target;

    setFormData((prev) => ({
      ...prev,
      [name]: name === "curDate" ? new Date(value) : value,
    }));
  };

  const resetForm = () => {
    setFormData({
      bookingStatus: "",
      curDate: new Date(),
      customerEmailId: "",
      customerName: "",
      customerPhoneNumber: "",
      customerStatus: "",
      invoice: "",
      source: "",
      testDriveStatus: "",
      executiveName: "",
    });
  };

  const save = async (e: React.FormEvent<HTMLFormElement>) => {
    e.preventDefault();

    try {
      await registerLead(formData);

      alert("Lead saved successfully.");
      resetForm();
    } catch (error) {
      console.error(error);
      alert("Failed to save lead.");
    }
  };

  return (
    <div className="lead-container">
      <h2>Create Lead</h2>

      <form onSubmit={save}>
        {/* Customer Details */}
        <div className="customer-container">
          <h3>Customer Details</h3>

          <label>Customer Name</label>
          <input
            type="text"
            name="customerName"
            value={formData.customerName}
            onChange={handleChange}
            placeholder="Enter Customer Name"
            required
          />

          <label>Customer Email</label>
          <input
            type="email"
            name="customerEmailId"
            value={formData.customerEmailId}
            onChange={handleChange}
            placeholder="Enter Customer Email"
          />

          <label>Customer Phone</label>
          <input
            type="text"
            name="customerPhoneNumber"
            value={formData.customerPhoneNumber}
            onChange={handleChange}
            placeholder="Enter Customer Phone"
            required
          />

          <label>Executive Name</label>

          <select
            name="executiveName"
            value={formData.executiveName}
            onChange={handleChange}
            disabled={executiveDisabled}
          >
            {executiveDisabled ? (
              <option value={formData.executiveName}>
                {formData.executiveName}
              </option>
            ) : (
              <>
                <option value="">Select Executive</option>

                {executives.map((executive) => (
                  <option key={executive.name} value={executive.name}>
                    {executive.name}
                  </option>
                ))}
              </>
            )}
          </select>
        </div>

        {/* Lead Details */}
        <div className="lead-form">
          <h3>Lead Details</h3>

          <label>Date</label>
          <input
            type="date"
            name="curDate"
            value={formData.curDate.toISOString().split("T")[0]}
            onChange={handleChange}
            disabled
          />

          <label>Customer Status</label>
          <select
            name="customerStatus"
            value={formData.customerStatus}
            onChange={handleChange}
            required
          >
            <option value="">Select Customer Status</option>
            <option value="Hot">Hot</option>
            <option value="Warm">Warm</option>
            <option value="Cold">Cold</option>
            <option value="Lost">Lost</option>
          </select>

          <label>Booking Status</label>
          <select
            name="bookingStatus"
            value={formData.bookingStatus}
            onChange={handleChange}
            required
          >
            <option value="">Select Booking Status</option>
            <option value="Yes">Yes</option>
            <option value="No">No</option>
          </select>

          <label>Invoice Status</label>
          <select
            name="invoice"
            value={formData.invoice}
            onChange={handleChange}
            required
          >
            <option value="">Select Invoice Status</option>
            <option value="Yes">Yes</option>
            <option value="No">No</option>
          </select>

          <label>Lead Source</label>
          <select
            name="source"
            value={formData.source}
            onChange={handleChange}
            required
          >
            <option value="">Select Lead Source</option>
            <option value="Walk In">Walk In</option>
            <option value="Tele">Tele</option>
            <option value="OEM">OEM</option>
            <option value="Digital">Digital</option>
          </select>

          <label>Test Drive Status</label>
          <select
            name="testDriveStatus"
            value={formData.testDriveStatus}
            onChange={handleChange}
            required
          >
            <option value="">Select Test Drive Status</option>
            <option value="Yes">Yes</option>
            <option value="No">No</option>
          </select>
        </div>

        <div className="button-container">
          <button type="submit">Save Lead</button>
        </div>
      </form>
    </div>
  );
};

export default Lead;
