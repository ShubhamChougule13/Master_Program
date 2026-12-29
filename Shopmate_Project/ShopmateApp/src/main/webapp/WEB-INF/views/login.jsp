<%@ include file="header.jsp" %>

<div class="auth-container">

    <div class="auth-card">

        <div class="auth-heading">
            <i class="bi bi-person-circle"></i>
            <h2>Welcome Back!</h2>
            <p>Login to your ShopMate account</p>
        </div>

        <form action="${pageContext.request.contextPath}/verify-login"
              method="post">

            <div class="mb-3">
                <label class="form-label">Username</label>
                <input type="text" name="username"
                       class="form-control"
                       placeholder="Enter your username" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Password</label>
                <input type="password" name="password"
                       class="form-control"
                       placeholder="Enter your password" required>
            </div>

            <button type="submit" class="btn btn-primary auth-button">
                Login
            </button>

        </form>

        <div class="auth-footer">
            <p>
                Don't have an account?
                <a href="${pageContext.request.contextPath}/register">
                    Register Now
                </a>
            </p>
        </div>

    </div>
</div>

<%@ include file="footer.jsp" %>