import { render, screen }from "@testing-library/react";
import { test, expect } from "vitest";
import "@testing-library/jest-dom"
import App from "./App";

 test("test 1", ()=>{
    render(<App />)
    expect(screen.getByText(/this is text/i)).toBeInTheDocument() 
 })
 
 test("test 2", ()=>{
    render(<App />)
    screen.getByText(/change/i).click()
    expect(screen.getByText("new text")).toBeInTheDocument()
 })