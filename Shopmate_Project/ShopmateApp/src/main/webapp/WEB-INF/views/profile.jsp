
<%@ include file="header.jsp" %>

<div class="container my-5">

    <div class="shop-heading">
        <h2>My Profile</h2>
        <p>View your registered customer information.</p>
    </div>

    <div class="row justify-content-center">

        <div class="col-md-7">

            <div class="cart-container">

                <h4 class="mb-4">Customer Information</h4>

                <div class="mb-3">
                    <label class="form-label">Customer ID</label>
                    <input type="text" class="form-control"
                           value="${customer.cid}" readonly>
                </div>

                <div class="mb-3">
                    <label class="form-label">Customer Name</label>
                    <input type="text" class="form-control"
                           value="${customer.customername}" readonly>
                </div>

                <div class="mb-3">
                    <label class="form-label">Age</label>
                    <input type="text" class="form-control"
                           value="${customer.age}" readonly>
                </div>

                <div class="mb-3">
                    <label class="form-label">Mobile Number</label>
                    <input type="text" class="form-control"
                           value="${customer.mobile}" readonly>
                </div>

                <div class="mb-3">
                    <label class="form-label">Email Address</label>
                    <input type="email" class="form-control"
                           value="${customer.email}" readonly>
                </div>

                <div class="mb-3">
                    <label class="form-label">Address</label>
                    <textarea class="form-control"
                              rows="3"
                              readonly>${customer.address}</textarea>
                </div>

                <a href="${pageContext.request.contextPath}/shop"
                   class="btn btn-primary">
                    Continue Shopping
                </a>

            </div>

        </div>

    </div>

</div>

<%@ include file="footer.jsp" %>
