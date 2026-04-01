package com.example

import com.example.api.TagTwoApi
import jakarta.enterprise.context.ApplicationScoped
import jakarta.ws.rs.core.Response

@ApplicationScoped
class TagTwoResource : TagTwoApi {
    override fun getThree(): Response {
        return Response.ok("three").build()
    }

    override fun getFour(): Response {
        return Response.ok("four").build()
    }
}
