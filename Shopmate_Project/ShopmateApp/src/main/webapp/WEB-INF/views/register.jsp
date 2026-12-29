<%@ include file="header.jsp" %>

<div class="auth-container">

    <div class="auth-card">

        <div class="auth-heading">
            <i class="bi bi-person-plus-fill"></i>
            <h2>Create Account</h2>
            <p>Register with ShopMate</p>
        </div>

        <form action="${pageContext.request.contextPath}/register-customer"
              method="post">

            <div class="mb-3">
                <label class="form-label">Customer Name</label>
                <input type="text" name="customername"
                       class="form-control"
                       placeholder="Enter your full name" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Age</label>
                <input type="number" name="age"
                       class="form-control"
                       placeholder="Enter your age"
                       min="1" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Mobile Number</label>
                <input type="tel" name="mobile"
                       class="form-control"
                       placeholder="Enter mobile number"
                       pattern="[0-9]{10}"
                       maxlength="10" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Address</label>
                <textarea name="address"
                          class="form-control"
                          rows="3"
                          placeholder="Enter your address"
                          required></textarea>
            </div>

            <div class="mb-3">
                <label class="form-label">Email Address</label>
                <input type="email" name="email"
                       class="form-control"
                       placeholder="Enter email address" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Username</label>
                <input type="text" name="username"
                       class="form-control"
                       placeholder="Choose a username" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Password</label>
                <input type="password" name="password"
                       class="form-control"
                       placeholder="Create password" required>
            </div>

            <button type="submit" class="btn btn-primary auth-button">
                Register
            </button>

        </form>

        <div class="auth-footer">
            <p>
                Already have an account?
                <a href="${pageContext.request.contextPath}/login">
                    Login Here
                </a>
            </p>
        </div>

    </div>
</div>

<%@ include file="footer.jsp" %>