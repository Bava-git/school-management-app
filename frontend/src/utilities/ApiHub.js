import axios from "axios";
import { toast } from 'sonner';

const baseApi = axios.create({
    // R2: base URL is configurable per environment (VITE_API_BASE_URL in frontend/.env)
    baseURL: import.meta.env.VITE_API_BASE_URL || "http://localhost:3000",
    headers: { "Content-Type": "application/json" },
});

baseApi.interceptors.request.use((config) => {
    const token = sessionStorage.getItem("authtoken");
    if (token) { config.headers.Authorization = `Bearer ${token}` }
    return config;
});

// R4: silent token refresh — on 401, exchange the stored refresh token for a new
// access token via POST /user/refresh, then transparently retry the original request.
let refreshPromise = null; // shared so concurrent 401s trigger only ONE refresh call

const handleSessionExpiry = (error) => {
    sessionStorage.clear();
    toast.error("Session expired. Please log in again.");
    window.location.href = "/login";
    return Promise.reject(error);
};

baseApi.interceptors.response.use(
    (response) => response,
    async (error) => {
        const originalRequest = error.config;

        // Only handle 401s on retryable requests; skip auth endpoints to avoid loops.
        // 403 means "authenticated but forbidden" — refreshing won't help, so pass it through.
        const isAuthCall =
            originalRequest?.url?.includes("/user/login") ||
            originalRequest?.url?.includes("/user/refresh");

        if (
            error.response?.status !== 401 ||
            !originalRequest ||
            originalRequest._retry ||
            isAuthCall
        ) {
            return Promise.reject(error);
        }

        const refreshToken = sessionStorage.getItem("refreshToken");
        if (!refreshToken) {
            return handleSessionExpiry(error);
        }

        try {
            // Single-flight: concurrent failing requests await the same refresh call.
            refreshPromise =
                refreshPromise || baseApi.post(`/user/refresh`, { refreshToken });

            const refreshResponse = await refreshPromise;
            refreshPromise = null;

            const { token, refreshToken: newRefreshToken } = refreshResponse.data || {};
            if (!token) throw new Error("No token returned from refresh");

            sessionStorage.setItem("authtoken", token);
            // Support backend token rotation: persist the new refresh token if provided.
            if (newRefreshToken) {
                sessionStorage.setItem("refreshToken", newRefreshToken);
            }

            // Retry the original request exactly once with the new access token.
            originalRequest._retry = true;
            originalRequest.headers.Authorization = `Bearer ${token}`;
            return baseApi(originalRequest);
        } catch (refreshError) {
            refreshPromise = null;
            return handleSessionExpiry(refreshError);
        }
    },
);

// ((((((((((((((((((((((((()))))))))))))))))))))))))

export const GetOneById = async (directURL, ID) => {
    try {
        let response = await baseApi.get(`${directURL}/${ID}`);
        if (isOk(response.status)) {
            return response.data;
        }
    } catch (error) {
        console.error(
            "method: GetOneById",
            "directURL: ", directURL,
            "ID: ", ID,
            "Error: ", error);
        toast.error("Failed to load data. Please try again.");
    }
}

// ((((((((((((((((((((((((()))))))))))))))))))))))))

export const GetAll = async (directURL) => {
    try {
        let response = await baseApi.get(`${directURL}`);
        if (isOk(response.status)) {
            return response.data;
        }
    } catch (error) {
        console.error(
            "method: GetAll",
            "directURL: ", directURL,
            "Error: ", error);
        toast.error("Failed to load data. Please try again.");
    }
}

// ((((((((((((((((((((((((()))))))))))))))))))))))))

export const Save = async (directURL, saveData) => {
    try {
        let response = await baseApi.post(`${directURL}`, saveData);
        if (isOk(response.status) && response.data.displayMessage) {
            toast.success(response.data.displayMessage, { duration: 2000 });
        }
        return response.status;
    } catch (error) {
        if (error.response) {
            return error.response.status;
        }
        console.error(
            "method: Save",
            "directURL: ", directURL,
            "saveData: ", saveData,
            "Error: ", error);
        toast.error("Failed to save data. Please try again.");
    }
}

// ((((((((((((((((((((((((()))))))))))))))))))))))))

export const SaveAll = async (directURL, saveData) => {
    try {
        let response = await baseApi.post(`${directURL}`, saveData);
        return response.status;
    } catch (error) {
        if (error.response) {
            return error.response.status;
        }
        console.error(
            "method: SaveAll",
            "directURL: ", directURL,
            "saveData: ", saveData,
            "Error: ", error);
        toast.error("Failed to save data. Please try again.");
    }
}

// ((((((((((((((((((((((((()))))))))))))))))))))))))

export const Delete = async (directURL, ID) => {
    try {
        let response = await baseApi.delete(`${directURL}/delete/${ID}`);
        return response.status;
    } catch (error) {
        if (error.response) {
            return error.response.status;
        }
        console.error(
            "method: Delete",
            "directURL: ", directURL,
            "ID: ", ID,
            "Error: ", error);
        toast.error("Failed to delete. Please try again.");
    }
}

// ((((((((((((((((((((((((()))))))))))))))))))))))))

export const Update = async (directURL, saveData) => {
    try {
        let response = await baseApi.put(`${directURL}`, saveData);
        return response.status;
    } catch (error) {
        if (error.response) {
            return error.response.status;
        }
        console.error(
            "method: Update",
            "directURL: ", directURL,
            "saveData: ", saveData,
            "Error: ", error);
        toast.error("Failed to update data. Please try again.");
    }
}

// ((((((((((((((((((((((((()))))))))))))))))))))))))
export const UploadData = async (directURL, saveData) => {
    try {
        // Fixed: removed manual Content-Type header — when using FormData,
        // the browser must set Content-Type with the correct multipart boundary.
        // Overriding it strips the boundary and breaks file uploads.
        let response = await baseApi.post(`${directURL}`, saveData);
        return response.status;
    } catch (error) {
        if (error.response) {
            return error.response.status;
        }
        console.error(
            "method: UploadData",
            "directURL: ", directURL,
            "saveData: ", saveData,
            "Error: ", error);
        toast.error("Failed to upload file. Please try again.");
    }
}

// ((((((((((((((((((((((((()))))))))))))))))))))))))

// R3: backend returns 201 on creates and 204 on deletes, so success checks must accept any 2xx.
export const isOk = (status) => status >= 200 && status < 300;

// Shared axios instance - always use this instead of raw axios so interceptors apply.
export { baseApi };